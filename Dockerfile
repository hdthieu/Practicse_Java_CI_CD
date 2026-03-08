# =====================================================================
# STAGE 1: BUILD - Dùng Maven để compile và đóng gói JAR
# =====================================================================
FROM maven:3.9.6-eclipse-temurin-17 AS build

# Thư mục làm việc bên trong container
WORKDIR /app

# Copy pom.xml trước để tận dụng Docker cache layer (chỉ download lại deps khi pom thay đổi)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy toàn bộ source code và build
COPY src ./src
RUN mvn clean package -DskipTests -B

# =====================================================================
# STAGE 2: RUN - Dùng JRE nhẹ để chạy ứng dụng (image nhỏ hơn nhiều)
# =====================================================================
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# Tạo user không phải root để tăng bảo mật
RUN addgroup --system appgroup && adduser --system --ingroup appgroup appuser

# Copy file JAR từ stage build
COPY --from=build /app/target/practicsejava-0.0.1-SNAPSHOT.jar app.jar

# Đổi quyền sở hữu sang user appuser
RUN chown appuser:appgroup app.jar

USER appuser

# Expose port mà Spring Boot lắng nghe
EXPOSE 8080

# Biến môi trường mặc định (có thể override qua docker-compose hoặc -e flag)
ENV SPRING_PROFILES_ACTIVE=docker

# Lệnh khởi chạy ứng dụng
ENTRYPOINT ["java", "-jar", "app.jar"]
