# LAB 12 – MÃ HÓA KHÓA CÔNG KHAI (RSA, ECC, RSA+AES, ECDSA, SQL SERVER)

## 1. Thông tin sinh viên

| Thông tin | Nội dung |
|---|---|
| Họ và tên | Nguyễn Hữu Bình |
| MSSV | 1150080005 |
| Lớp | 11_CNPM1 |
| Môn học | An toàn và bảo mật hệ thống thông tin |
| Bài thực hành | LAB 12 – Mã hóa khóa công khai (Tài liệu hướng dẫn: Lab 3) |

## 2. Mục tiêu và nội dung đã hoàn thành

| Phần / Bài | Lớp chính | Nội dung thực hiện |
|---|---|---|
| Dùng chung & DAO | `CryptoSupport`, `FileTextIO`, `DbConfig`, `HistoryDao` | Tiện ích Base64, UTF-8, AES-256-GCM, HKDF-SHA256, lưu/đọc tệp khóa, kết nối SQL Server qua JDBC `PreparedStatement` |
| Bài 3.1 – RSA (Console) | `RSACipher`, `RSADemo` | Sinh cặp khóa RSA-2048 / RSA-3072 (OAEP - SHA-256), mã hóa/giải mã `HELLO RSA`, đo thời gian tạo khóa |
| Bài 3.2 – RSA (Swing) | `frm_RSA` | Giao diện Swing sinh khóa, mã hóa/giải mã RSA, kiểm tra giới hạn byte plaintext |
| Bài 3.3 – ECC (ECIES) | `ECCCipher`, `frm_ECC` | Mã hóa đường cong elliptic `secp256r1` (ECDH + HKDF-SHA256 + AES-256-GCM), lưu/nạp khóa, kiểm thử khóa sai (`AEADBadTagException`) |
| Bài 3.4 – Hệ mã lai RSA + AES | `RSA_AES_Cipher`, `frm_RSA_AES` | Mã hóa văn bản dài (> 1000 ký tự) bằng AES-256-GCM và bọc khóa AES bằng RSA-2048 OAEP; nút **Sửa 1 ký tự bản mã** để kiểm tra tính toàn vẹn |
| Bài 3.5 – Chữ ký số ECDSA | `ECCSignature`, `frm_ECC_Signature` | Ký bằng khóa riêng, xác minh bằng khóa công khai (`SHA256withECDSA`), hiển thị `VALID` / `INVALID` |
| SQL Server & Menu | `frm_KetNoiSQL`, `frm_LichSu`, `frm_Menu` | Kết nối CSDL `LAB3_MaHoaKhoaCongKhai`, ghi/đọc nhật ký `dbo.History` và cửa sổ menu chính |

## 3. Cấu trúc thư mục

```text
LAB12/
├── 11_CNPM1_LAB12_1150080005_NguyenHuuBinh.docx
├── README.md
├── pom.xml
├── 03_SQL_SERVER/
│   ├── 01_Tao_CSDL.sql
│   ├── 02_Tao_TaiKhoan_LAB.sql
│   └── 03_KiemTra_LichSu.sql
└── src/
    └── main/
        └── java/
            └── week_03/
                ├── CryptoSupport.java
                ├── FileTextIO.java
                ├── DbConfig.java
                ├── HistoryDao.java
                ├── RSACipher.java
                ├── RSADemo.java
                ├── ECCCipher.java
                ├── RSA_AES_Cipher.java
                ├── ECCSignature.java
                ├── frm_KetNoiSQL.java
                ├── frm_LichSu.java
                ├── frm_RSA.java
                ├── frm_ECC.java
                ├── frm_RSA_AES.java
                ├── frm_ECC_Signature.java
                └── frm_Menu.java
```

## 4. Hướng dẫn cài đặt và chạy nhanh

1. **Khởi tạo SQL Server (SSMS):**
   - Chạy `03_SQL_SERVER/01_Tao_CSDL.sql` để tạo database `LAB3_MaHoaKhoaCongKhai` và bảng `dbo.History`.
   - Chạy `03_SQL_SERVER/02_Tao_TaiKhoan_LAB.sql` để tạo tài khoản `lab3_user` có quyền `SELECT, INSERT`.
   - Sau khi thực hành, chạy `03_SQL_SERVER/03_KiemTra_LichSu.sql` để kiểm tra và thống kê lịch sử.
2. **Biên dịch project Maven:**
   ```powershell
   mvn clean compile
   ```
3. **Chạy chương trình trong NetBeans:**
   - **Bài 3.1 (Console):** nhấp phải `week_03/RSADemo.java` → **Run File (`Shift + F6`)**.
   - **Menu chính (Bài 3.2 – 3.5 & SQL Server):** bấm **`F6`** (chạy `week_03.frm_Menu`), mở **Kết nối SQL Server** và bấm **Test Connection** trước khi chạy các bài cần ghi lịch sử.

## 5. Tài liệu báo cáo

- [Báo cáo thực hành LAB 12 – Nguyễn Hữu Bình](./11_CNPM1_LAB12_1150080005_NguyenHuuBinh.docx)

## 6. Lưu ý bảo mật

- Không lưu mật khẩu SQL Server trong mã nguồn hoặc tệp cấu hình; chỉ nhập trực tiếp trên form `frm_KetNoiSQL` khi chạy.
- Không đưa thư mục `target/` hoặc tệp chứa khóa riêng thật (`PRIVATE=`) lên kho lưu trữ công khai.
