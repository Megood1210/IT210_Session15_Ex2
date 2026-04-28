Phần 1
Câu lệnh UPDATE trên không tác động được vào CSDL dù không báo lỗi biên dịch vì:
-Thiếu @Modifying
+Spring Data JPA mặc định hiểu @Query là SELECT
+Nhưng đang dùng UPDATE nên không có @Modifying thì query không được thực thi ghi dữ liệu
-Thiếu @Transactional
+UPDATE cần chạy trong transaction
+Nếu không có transaction thì thay đổi không được commit

Phần 2
Cách xử lý "bẫy dữ liệu" (Edge case): Hệ thống nên phản hồi thế nào nếu Admin cố tình truyền vào
một orderId là số âm hoặc truyền vào mã của một đơn hàng đã ở trạng thái DELIVERED (Đã giao 
thành công):
-orderId âm:
if (orderId == null || orderId <= 0) {
  throw new IllegalArgumentException("Mã đơn hàng không hợp lệ");
  }
-Không tồn tại đơn hàng
int updated = repo.cancelFraudulentOrder(orderId);

if (updated == 0) {
throw new RuntimeException("Không tìm thấy đơn hàng hoặc không thể hủy");
}
-Đơn đã DELIVERED
+Phản hồi: throw new RuntimeException("Không thể hủy đơn đã giao");
