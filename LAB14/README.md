# LAB 14 – HÀM BĂM, CHỨNG CHỈ SỐ X.509 VÀ BCRYPT (MD5, SHA, FILE HASH, X.509, BCRYPT, SQL SERVER)

## 1. Thông tin sinh viên

| Thông tin | Nội dung |
|---|---|
| Họ và tên | Nguyễn Hữu Bình |
| MSSV | 1150080005 |
| Lớp | 11_CNPM1 |
| Môn học | An toàn và bảo mật hệ thống thông tin |
| Bài thực hành | LAB 14 – Hàm băm, Chứng chỉ số và BCrypt (Tài liệu hướng dẫn: Lab 5) |

## 2. Mục tiêu và nội dung đã hoàn thành

| Phần / Bài | Lớp chính | Nội dung thực hiện |
|---|---|---|
| Dùng chung & DAO | `HashUtil`, `FileTextIO`, `DbConfig`, `HistoryDao`, `UserDao` | Băm chuỗi UTF-8 và tệp theo khối 8 KB bằng `MessageDigest`, mở/lưu tệp văn bản UTF-8, quản lý kết nối SQL Server trong RAM (`char[]` mật khẩu), ghi/đọc `HashHistory`, `CertificateHistory`, `PasswordUsers` qua JDBC `PreparedStatement` |
| Bài 5.1 – Hàm băm MD5 | `MD5Util`, `frm_MD5` | Tính giá trị băm MD5 128 bit (32 ký tự HEX), kiểm thử chuỗi chuẩn `"abc"`, chuỗi rỗng và hiệu ứng tuyết lở (`"abc"` vs `"abd"`), lưu lịch sử vào `dbo.HashHistory` |
| Bài 5.2 – Họ hàm băm SHA | `SHAUtil`, `frm_SHA` | Tính đồng thời SHA-1 (160 bit), SHA-256 (256 bit) và SHA-512 (512 bit), đối chiếu bảng giá trị chuẩn và lưu lịch sử vào `dbo.HashHistory` |
| Bài 5.3 – Toàn vẹn tệp tin | `FileHashUtil`, `frm_FileHash` | Tính SHA-256 cho tệp tin, xuất tệp kiểm chứng `.sha256` theo định dạng `sha256sum`, xác minh `MATCH` / `MISMATCH` và đối chiếu với `certutil -hashfile` |
| Bài 5.4 – Chứng chỉ số X.509 | `SSLUtil`, `frm_SSL` | Sinh cặp khóa RSA 2048-bit và chứng chỉ X.509 v3 tự ký (`SHA256withRSA`, hạn 365 ngày) bằng BouncyCastle (`bcprov` + `bcpkix` 1.78.1), xuất PEM, kiểm tra bằng `certutil -dump` và ghi lịch sử vào `dbo.CertificateHistory` |
| Bài 5.5 – Băm mật khẩu BCrypt | `BCryptUtil`, `UserDao`, `frm_BCrypt` | Băm mật khẩu bằng thư viện jBCrypt (`cost = 12`, salt ngẫu nhiên 128-bit tạo chuỗi 60 ký tự `$2a$12$...`), xác minh mật khẩu, đăng ký/đăng nhập SQL Server trên bảng `dbo.PasswordUsers` |
| SQL Server & Menu | `frm_KetNoiSQL`, `frm_LichSu`, `frm_Menu` | Cấu hình kết nối CSDL `LAB5_HamBam`, xem 50 bản ghi mới nhất từ `dbo.HashHistory`, cửa sổ menu chính điều phối 7 form chức năng |

## 3. Cấu trúc thư mục

```text
LAB14/
├── 11_CNPM1_LAB14_1150080005_NguyenHuuBinh.docx
├── README.md
├── pom.xml
├── 03_SQL_SERVER/
│   ├── 01_TAO_CSDL.sql
│   ├── 02_TAO_TAI_KHOAN.sql
│   └── 03_KIEM_TRA.sql
└── src/
    └── main/
        └── java/
            └── week_05/
                ├── BCryptUtil.java
                ├── DbConfig.java
                ├── FileHashUtil.java
                ├── FileTextIO.java
                ├── HashUtil.java
                ├── HistoryDao.java
                ├── MD5Util.java
                ├── SHAUtil.java
                ├── SSLUtil.java
                ├── UserDao.java
                ├── frm_BCrypt.java
                ├── frm_FileHash.java
                ├── frm_KetNoiSQL.java
                ├── frm_LichSu.java
                ├── frm_MD5.java
                ├── frm_Menu.java
                ├── frm_SHA.java
                └── frm_SSL.java
```

## 4. Hướng dẫn cài đặt và chạy nhanh

1. **Khởi tạo SQL Server (SSMS):**
   - Chạy `03_SQL_SERVER/01_TAO_CSDL.sql` để tạo database `LAB5_HamBam` và 3 bảng `dbo.HashHistory`, `dbo.PasswordUsers`, `dbo.CertificateHistory`.
   - Chạy `03_SQL_SERVER/02_TAO_TAI_KHOAN.sql` để tạo tài khoản `lab5_user` có quyền `SELECT, INSERT`.
   - Sau khi thực hành, chạy `03_SQL_SERVER/03_KIEM_TRA.sql` để kiểm tra dữ liệu cả 3 bảng.
   - *(Lưu ý: trên form `frm_KetNoiSQL`, nhập đúng cổng TCP của SQL Server trên máy thực hành — ví dụ `1433` hoặc `14333`.)*
2. **Biên dịch project Maven:**
   ```powershell
   mvn clean compile
   ```
3. **Chạy chương trình trong NetBeans:**
   - Bấm **`F6`** để chạy `week_05.frm_Menu`, mở **Kết nối SQL Server** và bấm **Test Connection** trước khi chạy các bài cần ghi lịch sử (`5.1` – `5.5`).
   - Có thể chạy riêng từng form bằng **Run File (`Shift + F6`)**.

## 5. Tài liệu báo cáo

- [Báo cáo thực hành LAB 14 – Nguyễn Hữu Bình](./11_CNPM1_LAB14_1150080005_NguyenHuuBinh.docx)

## 6. Lưu ý bảo mật

- Không lưu mật khẩu SQL Server trong mã nguồn hoặc tệp cấu hình; chỉ nhập trực tiếp trên form `frm_KetNoiSQL` khi chạy (giữ trong mảng `char[]` ở RAM).
- Không dùng MD5 hoặc SHA-1 để lưu mật khẩu người dùng; bảng `dbo.PasswordUsers` chỉ lưu chuỗi băm BCrypt (`$2a$12$...`), không lưu mật khẩu gốc.
- Không đưa thư mục `target/` hoặc `data_lab5/` (tệp mẫu/chứng chỉ phát sinh khi thử nghiệm) lên kho lưu trữ công khai.
