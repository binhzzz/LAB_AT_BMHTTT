
# Lab 1: Examining SSH & Telnet in Wireshark

## 1. Thông tin sinh viên
- **Họ và tên sinh viên:** Nguyễn Hữu Bình
- **Mã số sinh viên:** 1150080005
- **Tên bài Lab:** Lab 1 – Examining SSH & Telnet in Wireshark

---

## 2. Nội dung đã thực hiện
1. **Thiết lập môi trường mạng ảo hóa (VMware Workstation Pro):**
   - Triển khai 02 máy ảo trên cùng phân đoạn mạng cô lập `VMnet1 (Host-only)`:
     - **Server:** Windows Server 2025 (`10.0.0.1`) – cài đặt và kích hoạt dịch vụ `OpenSSH SSH Server (sshd)` lắng nghe trên cổng TCP `22`, cấu hình rule Windows Firewall (`OpenSSH-Server-In-TCP`) cho phép kết nối vào cổng `22`.
     - **Client:** Windows 10 x64 (`10.0.0.2`) – sử dụng OpenSSH Client (`ssh`) và Wireshark để giám sát lưu lượng mạng.
2. **Kiểm tra kết nối và bắt gói tin giao thức SSH (`tcp.port == 22`):**
   - Kiểm tra thông mạng ICMP (`ping 10.0.0.1`) giữa Client và Server.
   - Bật bắt gói trên Wireshark tại giao diện `VMware Network Adapter VMnet1` với bộ lọc hiển thị `tcp.port == 22`.
   - Thực hiện kết nối SSH từ Client (`10.0.0.2`) tới Server (`10.0.0.1`), xác nhận host-key fingerprint lần đầu và thực hiện phiên làm việc từ xa.
3. **Phân tích gói tin và đối chiếu bảo mật giữa Telnet và SSH:**
   - Quan sát quá trình bắt tay TCP 3 bước (`SYN`, `SYN-ACK`, `ACK`), trao đổi phiên bản giao thức (`SSH-2.0-OpenSSH_for_Windows_8.1` / `9.5`), trao đổi khóa (`Key Exchange Init`, `ECDH`, `New Keys`) và dữ liệu mã hóa (`SSHv2 Encrypted packet`).
   - So sánh với đặc điểm truyền văn bản rõ (plaintext) của giao thức Telnet (TCP port `23`) và hoàn thiện phần trả lời câu hỏi lý thuyết – thực nghiệm.

---

## 3. Kết quả thực hiện
- **Kết nối mạng & dịch vụ:** Client (`10.0.0.2`) kết nối thông suốt tới Server (`10.0.0.1`) qua giao thức SSH trên cổng TCP `22` (`sshd` hoạt động ở trạng thái `Running`).
- **Kết quả bắt gói Wireshark:**
  - Đã ghi nhận đầy đủ vòng đời phiên SSHv2 trong file capture (`.pcapng`), thể hiện rõ giai đoạn thương lượng thuật toán/trao đổi khóa và toàn bộ phần tải dữ liệu (xác thực, câu lệnh) được mã hóa hoàn toàn (`Encrypted packet`), không thể đọc dưới dạng văn bản thuần.
- **Sản phẩm nộp trong thư mục Lab 1:**
  - `README.md`: Mô tả tổng quan bài thực hành và hướng dẫn kiểm tra.
  - Báo cáo trả lời đầy đủ 11 câu hỏi phần C kèm ảnh chụp bằng chứng từ môi trường thực hành.
  - File dữ liệu bắt gói Wireshark (`.pcapng`) và ảnh chụp màn hình minh chứng.

---

## 4. Lưu ý để giảng viên kiểm tra hoặc chạy lại bài làm
- **Cấu trúc mạng lab:** Hai máy ảo phải đặt cùng card mạng ảo `VMnet1 (Host-only)` với IP tĩnh cùng lớp mạng (`Server: 10.0.0.1`, `Client: 10.0.0.2`).
- **Tài khoản & dịch vụ trên Server (`10.0.0.1`):**
  - Dịch vụ `sshd` cần ở trạng thái `Running` (`Get-Service sshd`) và Windows Firewall mở cổng TCP `22` (`Profile: Any`).
  - Do máy Server đã cấu hình Active Directory Domain Services (`huubinh.local`), khi đăng nhập SSH bằng tài khoản cục bộ hoặc tài khoản miền cần ghi rõ định dạng `TENMAY\username` hoặc `huubinh\username` (ví dụ: `ssh huubinh\uitlab@10.0.0.1` hoặc `ssh Administrator@10.0.0.1`).
- **Kiểm tra file bắt gói Wireshark:**
  - Mở file `.pcapng` đính kèm bằng Wireshark và nhập bộ lọc `tcp.port == 22` ở thanh **Display Filter** để xem các gói bắt tay TCP, trao đổi khóa SSHv2 và các gói `Encrypted packet`.
  - Nếu chạy lại bài thực hành trên máy Client mới, cần xóa dòng host key cũ trong `%USERPROFILE%\.ssh\known_hosts` nếu IP Server thay đổi khóa.
