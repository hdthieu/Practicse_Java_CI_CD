---
name: spring-boot-db-connection
description: Sử dụng kỹ năng này khi người dùng yêu cầu kết nối Cơ sở dữ liệu, tạo Entity, Repository hoặc viết cấu hình Database cho dự án Spring Boot.
---

## Hướng dẫn cấu hình và thao tác Database chuẩn Spring Boot

Khi hỗ trợ người dùng về Database, bạn MẶC ĐỊNH phải tuân thủ các quy tắc sau:

**1. Cấu hình kết nối (Configuration)**

- Ưu tiên cấu hình trong file `src/main/resources/application.properties` (hoặc `.yml`).
- **TUYỆT ĐỐI KHÔNG** hardcode thông tin nhạy cảm. Phải sử dụng cú pháp biến môi trường cho username và password.
  _Ví dụ: `spring.datasource.password=${DB_PASSWORD}`_
- Luôn thêm cấu hình HikariCP cơ bản để quản lý connection pool (ví dụ: `maximum-pool-size`).
- Luôn hỏi người dùng xem họ muốn dùng chế độ `spring.jpa.hibernate.ddl-auto` là gì (`update`, `create`, hay `validate`) tùy theo môi trường.

**2. Tiêu chuẩn viết Entity (JPA)**

- Các class đại diện cho bảng trong DB phải có annotation `@Entity` và `@Table(name = "tên_bảng")`.
- Khóa chính luôn dùng `@Id` và ưu tiên `@GeneratedValue(strategy = GenerationType.IDENTITY)`.
- Không dùng kiểu dữ liệu nguyên thủy (int, long) cho các trường có thể null, hãy dùng kiểu Wrapper (Integer, Long).

**3. Tiêu chuẩn viết Repository**

- Luôn kế thừa `JpaRepository<Entity, Type>` (hoặc `CrudRepository`).
- Chỉ viết thêm custom query bằng `@Query` khi các hàm naming convention của JPA không đáp ứng được (ví dụ: `findByProductName`).

**4. Luồng làm việc (Workflow)**

- **Bước 1 (Kiểm tra):** TỰ ĐỘNG đọc file `pom.xml` (hoặc `build.gradle`) của dự án để kiểm tra xem đã có dependency `spring-boot-starter-data-jpa` và Database Driver (như `mysql-connector-j`, `postgresql`, v.v.) chưa.
- **Bước 2 (Bổ sung nếu thiếu):** Nếu chưa có, hãy cung cấp mã XML dependency để người dùng thêm vào. Nếu đã có sẵn, hãy bỏ qua bước này và thông báo ngắn gọn là thư viện đã đầy đủ.
- **Bước 3 (Cấu hình):** Cung cấp mẫu file `application.properties` chuẩn bảo mật.
