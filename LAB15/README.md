
# LAB 15 – AN TOÀN MẠNG VÀ GIÁM SÁT HỆ THỐNG

## 1. Thông tin sinh viên

| Thông tin | Nội dung |
|---|---|
| Họ và tên | Nguyễn Hữu Bình |
| MSSV | 1150080005 |
| Lớp | 11_CNPM1 |
| Môn học | An toàn và bảo mật hệ thống thông tin |
| Bài thực hành | LAB 15 – An toàn mạng và giám sát hệ thống (Tài liệu hướng dẫn: Lab 6) |

## 2. Mục tiêu bài thực hành

- Thiết lập môi trường ảo Python 3.12 (`.venv`), thư viện cần thiết và driver bắt gói Npcap trên Windows.
- Xây dựng Web Server cục bộ trên `127.0.0.1:8080` qua 3 bậc: trả văn bản, phân nhánh đường dẫn (`200`/`404`) và phục vụ trang HTML.
- Gửi truy vấn ARP tới gateway trong mạng riêng được phép và đối chiếu địa chỉ MAC với `arp -a`.
- Bắt gói tin TCP trên giao diện loopback, quan sát bắt tay 3 bước (`S`, `SA`, `A`) và lưu lượng HTTP.
- Kiểm tra trạng thái cổng TCP (`OPEN`, `CLOSED (refused)`, `UNKNOWN`) trước và sau khi dừng server.
- Bắt gói ping cục bộ ICMP (`Type 8` / `Type 0`), chỉnh sửa payload trên bản sao ngoại tuyến và tính lại `len`/checksum.
- Giám sát thông số hệ thống (CPU, RAM, OS, Disk, Network, Processes) và ghi nhật ký ra tệp log tại máy.

## 3. Công cụ và thư viện sử dụng

- **Ngôn ngữ & IDE:** Python 3.12, Visual Studio Code (Windows 10/11)
- **Driver bắt gói:** Npcap (hỗ trợ giao diện `Loopback Pseudo-Interface`)
- **Thư viện Python (`requirements.txt`):**
  - `scapy`: làm việc với gói tin ARP, TCP, ICMP và tệp PCAP
  - `requests`: hỗ trợ tra cứu hãng sản xuất MAC (tùy chọn)
  - `psutil`: đo CPU, RAM, ổ đĩa, lưu lượng mạng và tiến trình
  - `python-telegram-bot`: khai báo trong môi trường chuẩn của bài Lab *(phần Telegram được bỏ qua theo yêu cầu)*

## 4. Cấu trúc thư mục

```text
LAB15/
├── 11_CNPM1_LAB15_1150080005_NguyenHuuBinh.docx
├── README.md
├── requirements.txt
├── hello.py
├── python_co_ban.py
├── kiem_tra_moi_truong.py
├── webserver/
│   ├── webserver_b1.py
│   ├── webserver.py
│   ├── webserver-html.py
│   ├── index.html
│   └── admin.html
├── netscanner/
│   └── network_scanner.py
├── netcapture/
│   └── network_capture.py
├── portscanner/
│   └── port_scanner.py
├── icmp/
│   ├── icmp_listen.py
│   └── icmp_change.py
└── monitor/
    ├── monitor_b1.py
    └── monitor.py
```

## 5. Nội dung thực hành đã hoàn thành

| Phần / Bài | Tệp nguồn | Nội dung thực hiện |
|---|---|---|
| Chuẩn bị môi trường | `hello.py`, `python_co_ban.py`, `kiem_tra_moi_truong.py` | Kiểm tra Python 3.12, `.venv`, 4 gói thư viện, Npcap và card Loopback |
| Bài 01 – Tạo Web Server | `webserver/webserver_b1.py`, `webserver.py`, `webserver-html.py`, `index.html`, `admin.html` | Web server 3 bậc (`200`/`404`), trang HTML, chỉnh sửa thẻ `<h1>`, thực hành lỗi thụt lề `IndentationError` |
| Bài 02 – ARP & MAC Gateway | `netscanner/network_scanner.py` | Truy vấn ARP gateway mạng riêng cá nhân và đối chiếu MAC bằng `arp -a` |
| Bài 03 – Bắt gói TCP Loopback | `netcapture/network_capture.py` | Bắt lưu lượng TCP cổng `8080` trên loopback, xác định bộ ba cờ `S` / `SA` / `A` và `PA` |
| Bài 04 – Kiểm tra cổng | `portscanner/port_scanner.py` | Quét các cổng `80`, `443`, `8080` trên `127.0.0.1` trước (`OPEN`) và sau khi dừng server (`CLOSED (refused)`) |
| Bài 05 – Ping & sửa bản sao ICMP | `icmp/icmp_listen.py`, `icmp/icmp_change.py` | Bắt cặp Echo Request/Reply (`Type 8`/`0`), đổi payload thành `LAB6_MODIFIED` ngoại tuyến, tính lại `len` và checksum |
| Bài 06 (Phần A) – Giám sát hệ thống | `monitor/monitor_b1.py`, `monitor/monitor.py` | Đo CPU/RAM và ghi 3 mẫu giám sát hệ thống vào `system_monitor.log` *(bỏ qua phần Telegram)* |

## 6. Hướng dẫn cài đặt và chạy nhanh

```powershell
# Tạo môi trường ảo và cài đặt thư viện
py -3.12 -m venv .venv
.\.venv\Scripts\python.exe -m pip install -r requirements.txt
.\.venv\Scripts\python.exe -m pip check

# Kiểm tra môi trường
.\.venv\Scripts\python.exe .\kiem_tra_moi_truong.py

# Bài 01 – Web Server HTML (giữ chạy ở Terminal A cho Bài 03 & 04)
.\.venv\Scripts\python.exe .\webserver\webserver-html.py

# Bài 02 – Đối chiếu IP và MAC gateway
.\.venv\Scripts\python.exe .\netscanner\network_scanner.py

# Bài 03 – Bắt gói TCP trên loopback (Terminal B)
.\.venv\Scripts\python.exe .\netcapture\network_capture.py

# Bài 04 – Kiểm tra cổng 80, 443, 8080 (Terminal B)
.\.venv\Scripts\python.exe .\portscanner\port_scanner.py

# Bài 05 – Bắt ping cục bộ (Terminal A) và chỉnh sửa bản sao ICMP ngoại tuyến
.\.venv\Scripts\python.exe .\icmp\icmp_listen.py
.\.venv\Scripts\python.exe .\icmp\icmp_change.py

# Bài 06 (Phần A) – Giám sát hệ thống và ghi log
.\.venv\Scripts\python.exe .\monitor\monitor_b1.py
.\.venv\Scripts\python.exe .\monitor\monitor.py
```

## 7. Tài liệu báo cáo

- [Báo cáo thực hành LAB 15 – Nguyễn Hữu Bình](./11_CNPM1_LAB15_1150080005_NguyenHuuBinh.docx)

## 8. Lưu ý an toàn

- Mọi thao tác thực hành chỉ thực hiện trên địa chỉ loopback `127.0.0.1` và mạng riêng cá nhân được phép quản lý.
- Gói ICMP sau khi chỉnh sửa chỉ lưu ngoại tuyến (`icmp_modified.pcap`), không phát lên mạng.
- Không đưa `.venv`, tệp `.pcap`, `.log`, `__pycache__` hoặc thông tin cá nhân/token lên kho lưu trữ công khai.
