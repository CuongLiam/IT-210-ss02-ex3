# Analysis - Scope & Race Condition

## 1. Vì sao thông báo lỗi phải dùng Request Scope?

Thông báo lỗi đăng nhập chỉ cần hiển thị trong **1 request duy nhất** (sau khi submit form). Vì vậy phải lưu trong **Request Scope**.

Nếu lưu vào Session Scope:

* Thông báo lỗi sẽ bị giữ lại ở nhiều request sau
* Người dùng refresh trang vẫn thấy lỗi → sai UX
* Có thể gây nhầm lẫn trạng thái đăng nhập

---

## 2. Vì sao totalViewCount phải dùng Application Scope?

Application Scope là vùng nhớ dùng chung cho toàn bộ ứng dụng (tất cả user).

Nếu dùng Application:

* Mọi người dùng đều thấy cùng 1 giá trị
* Đếm tổng số lượt truy cập toàn hệ thống

Nếu dùng Session:

* Mỗi user có 1 biến riêng
* Ví dụ:

    * User A thấy: 3
    * User B thấy: 1
      → Sai yêu cầu "toàn hệ thống"

---

## 3. Race Condition là gì?

Race Condition xảy ra khi nhiều thread (user) cùng truy cập và thay đổi một biến chung **cùng lúc**, dẫn đến kết quả sai.

### Code lỗi:

```java
Integer count = (Integer) application.getAttribute("totalViewCount");
if (count == null) count = 0;
count++;
application.setAttribute("totalViewCount", count);
```

### Vấn đề:

* 2 user cùng đọc `count = 5`
* Cả hai cùng tăng → đều thành 6
* Đáng lẽ phải là 7 → bị sai

---

## 4. Cách khắc phục

Sử dụng đồng bộ (synchronized):

```java
synchronized (application) {
    Integer count = (Integer) application.getAttribute("totalViewCount");
    if (count == null) count = 0;
    count++;
    application.setAttribute("totalViewCount", count);
}
```

### Ý nghĩa:

* Chỉ 1 thread được phép truy cập tại 1 thời điểm
* Tránh xung đột dữ liệu

---

## 5. Kết luận

* Request Scope → dữ liệu tạm thời (error)
* Session Scope → dữ liệu người dùng (login)
* Application Scope → dữ liệu toàn hệ thống
* Race Condition → cần synchronized để đảm bảo đúng dữ liệu
