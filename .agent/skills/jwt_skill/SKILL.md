---
name: spring-security-jwt
description: Kỹ năng bắt buộc khi thiết lập Authentication/Authorization, Spring Security, cấu hình JWT (Access Token, Refresh Token) cho dự án Spring Boot.
---

## Hướng dẫn triển khai Spring Security 6 & JWT

Khi nhận yêu cầu viết code liên quan đến bảo mật, đăng nhập, hoặc JWT, MẶC ĐỊNH tuân thủ các quy tắc sau:

**1. Tiêu chuẩn Công nghệ:**

- Sử dụng Spring Security 6 (tương thích Spring Boot 3.x).
- Sử dụng thư viện `jjwt` (io.jsonwebtoken) bản mới nhất để xử lý token.

**2. Tiêu chuẩn Bảo mật (Cực kỳ quan trọng):**

- **KHÔNG hardcode Secret Key.** Bắt buộc hướng dẫn người dùng cấu hình `jwt.secret` và `jwt.expiration` trong file `application.properties`.
- Secret Key phải đủ độ dài (ví dụ: tạo key cho thuật toán HS256).
- Mật khẩu lưu trong Database PHẢI được mã hóa bằng `BCryptPasswordEncoder`.

**3. Cấu trúc Token (Access & Refresh):**

- Access Token có hạn ngắn (VD: 15-30 phút).
- Refresh Token có hạn dài (VD: 7 ngày). Khi thiết kế Entity `User`, cân nhắc tạo thêm bảng `RefreshToken` (hoặc trường trong bảng User) để quản lý, cho phép thu hồi (revoke) token khi người dùng đăng xuất.

**4. Cấu trúc Code (Architecture):**
Cần chia rõ các file khi cấp code:

- `SecurityConfig`: Cấu hình phân quyền API, tắt CSRF, thiết lập Session thành `STATELESS` (không dùng session của server).
- `JwtAuthenticationFilter`: Lớp Filter chặn mọi request để kiểm tra `Authorization` header.
- `JwtService`: Lớp chuyên tạo (generate), giải mã (decode) và xác thực (validate) token.
- `AuthService`: Lớp xử lý nghiệp vụ login, đăng ký, refresh token.

**5. Luồng làm việc (Workflow):**

- Kiểm tra file `pom.xml` xem đã có `spring-boot-starter-security` và `jjwt` chưa, nếu chưa hãy cung cấp dependency.
- Khi cung cấp mã `JwtFilter`, phải đảm bảo xử lý lỗi (Exception) tinh tế, không làm văng lỗi 500 ra ứng dụng khi Token hết hạn.
