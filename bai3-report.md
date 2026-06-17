# Bài tập 3 - Bảo vệ kho hàng: Tích hợp Spring Security cơ bản

## Phần 1 - Phân tích logic

**Câu hỏi:** Tại sao khi truy cập `/products`, danh sách sản phẩm hiển thị mà không cần đăng nhập?

**Trả lời:**

Khi project Spring Boot **chưa có dependency `spring-boot-starter-security`**, không có bất kỳ cơ chế bảo mật nào được kích hoạt. Cụ thể:

1. **Không có Security Filter Chain:** Spring Security hoạt động dựa trên một chuỗi các filter (`SecurityFilterChain`) chặn mọi HTTP request trước khi đến Controller. Khi không có dependency Security, chuỗi filter này **không tồn tại**.

2. **Request đi thẳng đến Controller:** Không có filter nào kiểm tra xác thực → `DispatcherServlet` nhận request và chuyển thẳng đến `ProductController.getAllProducts()` → trả về danh sách sản phẩm.

3. **Không có trang đăng nhập:** Không có cơ chế chuyển hướng người dùng chưa xác thực sang trang login.

**Tóm lại:** Thiếu dependency `spring-boot-starter-security` đồng nghĩa với việc ứng dụng **hoàn toàn không có lớp bảo mật**, mọi endpoint đều public.