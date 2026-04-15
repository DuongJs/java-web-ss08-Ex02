
Lý do hệ thống trả về 400 Bad Request và hiện trang trắng, dù đã có đoạn `if (bindingResult.hasErrors())`, nằm ở **thứ tự khai báo tham số `BindingResult` chưa đúng** trong Controller.

Trong Spring MVC có quy tắc bắt buộc: `BindingResult` **phải được đặt ngay sau** tham số DTO có annotation `@Valid` (hoặc `@Validated`).

Nếu có tham số khác (chẳng hạn `Model model` hoặc `HttpServletRequest`) đứng xen giữa DTO và `BindingResult`, Spring sẽ không gán lỗi vào `BindingResult` được. Khi validation thất bại (ví dụ nhập tuổi 16), request bị chặn từ trước khi vào thân hàm và Spring ném `MethodArgumentNotValidException` (hoặc `BindException`), nên phản hồi là 400. Vì vậy đoạn xử lý lỗi trong method thực tế không được chạy.