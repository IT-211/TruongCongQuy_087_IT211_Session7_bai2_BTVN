# PHÂN TÍCH CƠ CHẾ CHẶN LUỒNG TRONG SPRING AOP

## 1. Tại sao việc chỉ in log trong `@Before` Advice không thể ngăn chặn phương thức gốc?

* Trong kiến trúc Spring AOP, `@Before` Advice được thiết kế để chạy trước khi phương thức gốc (Target method) được kích hoạt.
* Tuy nhiên, luồng thực thi (Execution Flow) của chương trình chỉ bị gián đoạn nếu một trong hai điều kiện sau xảy ra bên trong Advice:

1. Ứng dụng gặp sự cố nghiêm trọng (Crash/Out of Memory).
2. Advice chủ động ném ra một Ngoại lệ (`Exception`).

* Khi ta chỉ sử dụng lệnh `System.out.println()`, đó thuần túy là một câu lệnh thực thi tuần tự. 
* Sau khi in chuỗi ký tự ra console, `@Before` Advice hoàn thành nhiệm vụ của nó một cách thành công (Normal Return). 
* Spring AOP sẽ hiểu rằng không có rào cản nào xảy ra và lập tức chuyển quyền điều khiển sang phương thức gốc `addProduct()`.

* Hậu quả là thông báo bị từ chối vẫn in, nhưng sản phẩm vẫn được thêm vào cơ sở dữ liệu, 
* gây ra lỗ hổng bảo mật nghiêm trọng (Bypass Access Control).

## 2. Giải pháp khắc phục
* Để "chặt đứt" luồng chạy ngay lập tức, ta phải tận dụng cơ chế lan truyền ngoại lệ (Exception Propagation). 
* Khi `@Before` ném ra một `RuntimeException`, Spring AOP sẽ bắt lấy ngoại lệ này, hủy bỏ việc gọi phương thức gốc, 
* và đẩy ngoại lệ ngược ra phía Controller/Client để xử lý lỗi (ví dụ: trả về HTTP Status 403 Forbidden).