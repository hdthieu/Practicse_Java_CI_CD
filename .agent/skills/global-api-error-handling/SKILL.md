---
name: global-api-error-handling
description: Kỹ năng chuẩn hóa cấu trúc trả về lỗi (Error Response) cho mọi dự án Backend (Java, Node.js, Python, Go,...). Sử dụng khi thiết kế API, viết Global Exception Handler hoặc Error Middleware.
---

## Tiêu chuẩn Xử lý lỗi API (Global Error Handling Standard)

Khi nhận yêu cầu viết code xử lý lỗi cho bất kỳ ngôn ngữ/framework nào, MẶC ĐỊNH tuân thủ 4 nguyên tắc sau:

**1. Cấu trúc JSON Đồng nhất (Consistent Response)**
Mọi API khi xảy ra lỗi BẮT BUỘC phải trả về cấu trúc JSON sau (không được tự ý thay đổi key):

```json
{
  "success": false,
  "timestamp": "2026-03-03T19:45:00.123Z",
  "status": 400,
  "code": "ERR_VALIDATION_FAILED",
  "message": "Dữ liệu đầu vào không hợp lệ.",
  "path": "/api/users",
  "details": []
}
```
