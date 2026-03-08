---
name: java-workspace-rules
description: Quy tắc bắt buộc khi viết code, sửa lỗi hoặc tạo tính năng mới cho dự án Java Spring Boot. Sử dụng skill này mỗi khi thao tác với mã nguồn Java.
---

## Cách làm việc (How to use it)

**1. Tiêu chuẩn Công nghệ & Cấu trúc (Workspace Rules)**

- Công nghệ chính: Java 17, Spring Boot, Maven.
- Cấu trúc thư mục: Luôn tuân theo chuẩn Maven (`src/main/java` cho source code).
- Quy tắc đặt tên:
  - `PascalCase` cho Tên Lớp (Class) và Interface.
  - `camelCase` cho Tên biến (Variable) và Phương thức (Method).

**2. Các giới hạn - KHÔNG ĐƯỢC LÀM**

- KHÔNG sử dụng `System.out.println()` để log trong production. Hãy dùng thư viện Logger.
- KHÔNG bao giờ để trống khối lệnh `catch` (Swallow exceptions).
- KHÔNG hardcode (viết cứng) các thông tin nhạy cảm.

**3. Tổ chức mã nguồn**

- **Controller:** Chỉ xử lý routing và HTTP requests.
- **Service:** Nơi chứa toàn bộ logic nghiệp vụ (Business logic).
- **Repository:** Chuyên giao tiếp với Cơ sở dữ liệu (hiện tại có thể dùng dữ liệu giả như comment trong file Application).

**4. Tự kiểm tra lại (Self-Check)**
Trước khi đưa ra code, Agent phải tự rà soát:

- Code có nguy cơ văng lỗi `NullPointerException` không?
- Đã đóng các luồng kết nối chưa?
- Đã import đầy đủ các gói thư viện ở đầu file chưa?
