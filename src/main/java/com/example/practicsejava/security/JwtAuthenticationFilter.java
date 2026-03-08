package com.example.practicsejava.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.practicsejava.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        // ① Đọc header Authorization từ request
        final String authHeader = request.getHeader("Authorization");    
        // ② Không có token hoặc không bắt đầu bằng "Bearer " → bỏ qua
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        try {
            // ③ Cắt "Bearer " (7 ký tự) để lấy token thật
            final String token = authHeader.substring(7);
            // ④ Đọc username từ token
            final String username = jwtService.extractUsername(token);
            // ⑤ Chỉ xử lý nếu có username VÀ chưa được xác thực
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // ⑥ Load thông tin user từ DB
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                // ⑦ Kiểm tra token có hợp lệ không
                if (jwtService.isTokenValid(token, userDetails)) {
                    // ⑧ Tạo object xác thực và đặt vào SecurityContext
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            userDetails,
                            null,
                            userDetails.getAuthorities());
                    authToken.setDetails(
                            new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
        } catch (Exception e) {
            // ⑨ Token lỗi/hết hạn → KHÔNG crash server, chỉ ghi log
            // Request sẽ tiếp tục nhưng không được xác thực → trả về 401
            logger.error("JWT authentication failed: " + e.getMessage());
        }
        // ⑩ Luôn cho request đi tiếp
        filterChain.doFilter(request, response);
    }
}
