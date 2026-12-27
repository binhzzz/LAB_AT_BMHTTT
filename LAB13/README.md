# LAB 13 – TRAO ĐỔI KHÓA DIFFIE–HELLMAN VÀ TCP SOCKET (ALICE, BOB, DESCS, AES-GCM, SQL SERVER)

## 1. Thông tin sinh viên

| Thông tin | Nội dung |
|---|---|
| Họ và tên | Nguyễn Hữu Bình |
| MSSV | 1150080005 |
| Lớp | 11_CNPM1 |
| Môn học | An toàn và bảo mật hệ thống thông tin |
| Bài thực hành | LAB 13 – Trao đổi khóa Diffie–Hellman và TCP Socket (Tài liệu hướng dẫn: Lab 4) |

## 2. Mục tiêu và nội dung đã hoàn thành

| Phần / Bài | Lớp chính | Nội dung thực hiện |
|---|---|---|
| Dùng chung & DAO | `CryptoUtil`, `LocalExchange`, `FileTextIO`, `DbConfig`, `HistoryDao` | Sinh cặp khóa DH 2048-bit, tính bí mật chung, băm SHA-256 tạo vân tay/khóa DES/AES-GCM, trao đổi tệp qua `data_lab4`, kết nối SQL Server qua JDBC `PreparedStatement` |
| Bài 4.1 – Alice – Bob – DESCS | `frm_Alice`, `frm_Bob`, `frm_DESCS` | Mô phỏng trao đổi khóa Diffie–Hellman (dùng chung tham số `p, g`), đối chiếu vân tay SHA-256 chống MITM, dẫn xuất khóa DES 8 byte (`A.txt`, `B.txt`), mã hóa/giải mã DES-CBC và lưu/mở tệp bản mã |
| Bài 4.2 – TCP Socket (CLI & Swing) | `SocketProtocol`, `socket_Server`, `socket_Client`, `ServerWorker`, `frm_socket_Server`, `frm_socket_Client` | Bắt tay DH 2048-bit trên kênh TCP cổng `12345`, dẫn xuất khóa phiên AES 128-bit (`AES/GCM/NoPadding`), chạy song song bản dòng lệnh (CLI) và giao diện Swing (tách luồng nền `ServerWorker` chống treo UI) |
| SQL Server & Menu | `frm_KetNoiSQL`, `frm_LichSu`, `frm_Menu` | Kết nối CSDL `LAB4_DHSocket`, ghi/đọc nhật ký `dbo.EventHistory` (chỉ lưu tác nhân, thao tác, trạng thái `SUCCESS`/`FAIL`), cửa sổ menu chính điều phối 7 form chức năng |

## 3. Cấu trúc thư mục

```text
LAB13/
├── 11_CNPM1_LAB13_1150080005_NguyenHuuBinh.docx
├── README.md
├── pom.xml
├── 03_SQL_SERVER/
│   ├── 01_Tao_CSDL.sql
│   ├── 02_Tao_User_SQL.sql
│   └── 03_Kiem_Tra.sql
└── src/
    └── main/
        └── java/
            └── week_04/
                ├── CryptoUtil.java
                ├── DbConfig.java
                ├── FileTextIO.java
                ├── HistoryDao.java
                ├── LocalExchange.java
                ├── ServerWorker.java
                ├── SocketProtocol.java
                ├── socket_Client.java
                ├── socket_Server.java
                ├── frm_Alice.java
                ├── frm_Bob.java
                ├── frm_DESCS.form
                ├── frm_DESCS.java
                ├── frm_KetNoiSQL.java
                ├── frm_LichSu.java
                ├── frm_Menu.java
                ├── frm_socket_Client.java
                └── frm_socket_Server.java
```

## 4. Hướng dẫn cài đặt và chạy nhanh

1. **Khởi tạo SQL Server (SSMS):**
   - Chạy `03_SQL_SERVER/01_Tao_CSDL.sql` để tạo database `LAB4_DHSocket` và bảng `dbo.EventHistory`.
   - Chạy `03_SQL_SERVER/02_Tao_User_SQL.sql` để tạo tài khoản `lab4_user` có quyền `SELECT, INSERT`.
   - Sau khi thực hành, chạy `03_SQL_SERVER/03_Kiem_Tra.sql` để kiểm tra và thống kê lịch sử sự kiện.
   - *(Lưu ý: trên form `frm_KetNoiSQL`, nhập đúng cổng TCP của SQL Server trên máy thực hành — ví dụ `1433` hoặc `14333`.)*
2. **Biên dịch project Maven:**
   ```powershell
   mvn clean compile
   ```
3. **Chạy chương trình trong NetBeans:**
   - **Bài 4.2 (Chế độ dòng lệnh – CLI):** nhấp phải `week_04/socket_Server.java` → **Run File (`Shift + F6`)**, sau đó chạy `week_04/socket_Client.java` (`Shift + F6`). Dừng server bằng nút **Stop** đỏ trước khi chuyển sang bản Swing.
   - **Menu chính (Bài 4.1, Bài 4.2 Swing & SQL Server):** bấm **`F6`** (chạy `week_04.frm_Menu`), mở **Kết nối SQL Server** và bấm **Test Connection** trước khi chạy các bài cần ghi lịch sử.

## 5. Tài liệu báo cáo

- [Báo cáo thực hành LAB 13 – Nguyễn Hữu Bình](./11_CNPM1_LAB13_1150080005_NguyenHuuBinh.docx)

## 6. Lưu ý bảo mật

- Không lưu mật khẩu SQL Server trong mã nguồn hoặc tệp cấu hình; chỉ nhập trực tiếp trên form `frm_KetNoiSQL` khi chạy (giữ trong mảng `char[]` ở RAM).
- Không ghi khóa riêng (`private key`), bí mật chung (`shared secret`) hay bản rõ xuống tệp hoặc bảng `dbo.EventHistory`.
- Không đưa thư mục `target/` hoặc `data_lab4/` lên kho lưu trữ công khai.
