
# LAB1_MaHoaCoDien

## 1. Giới thiệu
Đây là project bài thực hành môn Java, xây dựng chương trình mã hóa và giải mã văn bản bằng thuật toán **Caesar Cipher** sử dụng ngôn ngữ Java.

Chương trình được thiết kế với giao diện đồ họa Java Swing, hỗ trợ người dùng nhập văn bản, nhập khóa và thực hiện mã hóa hoặc giải mã.

## 2. Công nghệ sử dụng
- **Ngôn ngữ:** Java
- **Giao diện:** Java Swing
- **IDE:** Apache NetBeans
- **Quản lý thư viện:** Maven
- **JDBC Driver:** Microsoft SQL Server JDBC (được khai báo trong Dependencies).

## 3. Chức năng chính
- **Encrypt:** Mã hóa văn bản theo thuật toán Caesar Cipher.
- **Decrypt:** Giải mã văn bản đã được mã hóa.
- **Open Ciphertext File:** Mở tệp văn bản chứa nội dung cần xử lý.
- **Save Ciphertext File:** Lưu nội dung mã hóa ra tệp.
- **Key:** Nhập khóa là một số nguyên để thực hiện mã hóa và giải mã.

## 4. Cấu trúc dự án

```text
LAB1_MaHoaCoDien/
│
├── Source Packages/
│   └── week_01/
│       ├── LAB1_MaHoaCoDien.java
│       └── NewJFrame.java
│
├── Dependencies/
│   └── mssql-jdbc-12.8.1.jre11.jar
│
├── Java Dependencies/
│
├── Project Files/
│   └── pom.xml
│
└── README.md
```

## 5. Hướng dẫn chạy chương trình

**Bước 1:** Cài đặt JDK phù hợp với phiên bản Java của project.

**Bước 2:** Mở Apache NetBeans IDE.

**Bước 3:** Chọn File → Open Project và mở thư mục `LAB1_MaHoaCoDien`.

**Bước 4:** Chờ Maven tải và cấu hình các thư viện cần thiết.

**Bước 5:** Nhấn chuột phải vào project và chọn Run hoặc nhấn phím F6 để chạy chương trình.

## 6. Nguyên lý hoạt động

Thuật toán Caesar Cipher thực hiện mã hóa bằng cách dịch chuyển từng ký tự trong văn bản theo một số vị trí xác định dựa trên khóa (Key).

- Mã hóa: Dịch chuyển ký tự theo chiều tiến.
- Giải mã: Dịch chuyển ký tự theo chiều ngược lại.

Ví dụ với khóa `3`:

- Văn bản gốc: `ABC`
- Văn bản sau mã hóa: `DEF`
- Văn bản sau giải mã: `ABC`

## 7. Tác giả
Project được thực hiện phục vụ mục đích học tập và thực hành lập trình Java.
