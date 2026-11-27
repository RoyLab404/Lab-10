# Lab 10 – Observer cho lịch chiếu

| Thông tin | Nội dung |
|---|---|
| Họ và tên | Huỳnh Ngọc Khang |
| MSSV | 4651050116 |
| Lớp | CNTT46D |
| Bài tập | Exercise 8.6 và 8.7 |

Trong lab này em áp dụng mẫu Observer cho `Program` của bài 6.13. Em dùng lại `Show` và `Movie` từ Lab08, còn hai bài Observer được đặt trong hai package riêng để có thể chạy và xem kết quả từng bài.

## Lớp Program của bài 6.13

Em dùng `EnumMap<Day, Show>` để lưu lịch từ thứ Hai đến Chủ nhật. Mỗi ngày có đúng một `Show`. Ngày trống được biểu diễn bằng `NullShow` và có thể kiểm tra bằng `Program.isNullShow(show)`. Khi gọi `get(day)`, chương trình trả về bản sao của suất chiếu, kể cả khi đó là `NullShow`.

Cả hai lớp `ObservableProgram` đều kế thừa lớp `Program` này. Em giữ phần cập nhật lịch trong lớp cha và gọi observer sau khi cập nhật xong.

## Bài 8.6 – Push

Em tạo một interface `ProgramObserver` cho cả ba thao tác. `ObservableProgram` giữ một danh sách observer và gọi phương thức tương ứng trong bảng dưới đây.

| Thao tác | Phương thức gọi trên observer |
|---|---|
| Thêm hoặc thay suất chiếu | `showAdded(show, day)` |
| Gỡ suất chiếu trong một ngày | `showRemoved(show, day)` |
| Xóa lịch cả tuần | `programCleared()` |

Khi gỡ, em lấy bản sao của suất chiếu trước khi xóa để gửi cho observer sau khi đã cập nhật lịch. Observer nhận sẵn `Show` và `Day` cho thao tác thêm và gỡ, nên có thể dùng ngay dữ liệu được gửi. Khi gỡ một ngày đang trống, `Show` được gửi là `NullShow`.

Trong `Exercise6Demo`, em đăng ký `ConcreteProgramObserver` để in thông báo ra Console. Em thêm hai phim, gỡ phim thứ Hai rồi xóa cả lịch.

```text
Thêm MONDAY: Arrival (2016)
Thêm FRIDAY: Coco (2017)
Gỡ MONDAY: Arrival (2016)
Đã xóa toàn bộ lịch chiếu
```

## Bài 8.7 – Pull

Em tách observer thành hai interface theo loại sự kiện.

| Interface | Sự kiện nhận được |
|---|---|
| `ProgramAdditionObserver` | Thêm hoặc thay suất chiếu |
| `ProgramRemovalObserver` | Gỡ suất chiếu hoặc xóa cả lịch |

Khi có thông báo, observer nhận `Iterable<Show>` và tự duyệt để đọc lịch hiện tại. Mỗi lần duyệt có đủ bảy ngày theo thứ tự từ thứ Hai đến Chủ nhật. Mỗi phần tử là bản sao lấy từ `get(day)`. Em truyền `Iterable<Show>` cho cả sự kiện xóa lịch để observer cũng có thể đọc trạng thái sau khi xóa.

Em áp dụng nguyên lý phân tách giao diện bằng cách cho observer đăng ký đúng nhóm sự kiện mà nó cần. Đối tượng truyền vào callback chỉ cung cấp cách duyệt lịch. Các phương thức `add()`, `remove()` và `clear()` thuộc về `Program`, còn iterator của lịch không hỗ trợ xóa phần tử.

Trong `Exercise7Demo`, em thực hiện cùng các thao tác như bài 8.6. Observer bỏ qua ngày trống và in các phim còn trong lịch sau mỗi thao tác.

```text
Sau khi thêm: Arrival (2016)
Sau khi thêm: Arrival (2016), Coco (2017)
Sau khi gỡ: Coco (2017)
Sau khi xóa lịch: lịch trống
```

## Mở và chạy trong Eclipse

1. Trong Eclipse, chọn **File → Import → General → Existing Projects into Workspace**.
2. Chọn thư mục chứa file `.project` (`Lab-10` nếu clone từ GitHub hoặc `Practice/Lab 10` trong workspace môn học), đánh dấu project **Lab 10** và nhấn **Finish**.
3. Project đặt mức Java 17. Dùng JDK 17 trở lên trong Eclipse.
4. Mở từng lớp dưới đây và chọn **Run As → Java Application**.
   - `lab10.exercise6.Exercise6Demo`
   - `lab10.exercise7.Exercise7Demo`

## Tài liệu tham khảo

- [DesignBook – Lời giải bài 6.13](https://codesample.info/samples/designbook/solutions6/Exercise13.html).
- [DesignBook – Sơ đồ bài 8.6](https://codesample.info/samples/designbook/solutions8/Exercise06.html) và [sơ đồ bài 8.7](https://codesample.info/samples/designbook/solutions8/Exercise07.html).
