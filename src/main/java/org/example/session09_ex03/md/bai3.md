## Công cụ cần dùng: Cookie
### Lý do chọn Cookie:

- Cookie là dữ liệu được lưu trên trình duyệt của khách hàng (client-side).
- Có thể thiết lập thời gian sống (maxAge) lên đến 30 ngày (hoặc lâu hơn).
- Cookie vẫn tồn tại khi người dùng tắt trình duyệt, tắt máy, và mở lại sau nhiều ngày → đáp ứng đúng nghiệp vụ “nhớ thiết lập ít nhất 30 ngày”.

### Tại sao không dùng Session?

- Session chỉ tồn tại trong một phiên làm việc (session scope).
- Session sẽ bị xóa ngay khi người dùng đóng tab/trình duyệt → không đáp ứng yêu cầu “hôm sau mở lại vẫn là nền đen”.

### Chống bẫy dữ liệu XSS (Hacker nhòm ngó):

- Sử dụng cờ HttpOnly = true khi tạo cookie.
- HttpOnly cookie không thể bị đọc hoặc sửa bởi JavaScript (document.cookie).
- Ngay cả khi hacker inject được <script> (XSS), chúng cũng không thể truy cập cookie này → bảo vệ an toàn cấu hình Dark Mode.