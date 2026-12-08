# LAB 8 – DNS Spoofing và DNS Cache Poisoning

## 1. Thông tin sinh viên

| Thông tin | Nội dung |
|---|---|
| Họ và tên | Nguyễn Hữu Bình |
| MSSV | 1150080005 |
| Lớp | CNPM1 |
| STT | 11 |
| Môn học | An toàn và bảo mật hệ thống thông tin |
| Bài thực hành | LAB 8 |

## 2. Mục tiêu bài thực hành

- Tìm hiểu nguyên lý hoạt động của hệ thống DNS.
- Tìm hiểu cơ chế phân giải tên miền thông qua `/etc/hosts`.
- Phân tích DNS Spoofing và DNS Cache Poisoning.
- Tìm hiểu vai trò của DNS Transaction ID, UDP Port và TTL.
- Xây dựng môi trường thực hành DNSLAB riêng biệt.
- Cấu hình Firewall pfSense để cô lập mạng thực hành.
- Tìm hiểu DNSSEC và các biện pháp bảo vệ hệ thống DNS.

## 3. Môi trường thực hành

### Công cụ và phần mềm

- VMware Workstation.
- pfSense Community Edition 2.7.2.
- Kali Linux.
- Ubuntu Server 24.04.5 LTS.
- BIND9 (dự kiến triển khai).
- Wireshark.
- Windows PowerShell.

## 4. Mô hình hệ thống mạng

```mermaid
flowchart TD
    INTERNET[Internet]
    WAN[VMnet8 - NAT]
    FW[pfSense Firewall]
    LAN[VMnet1 - LAN]
    DNSLAB[VMnet4 - DNSLAB]
    WEB[WEB-PROXY]
    DNS[DNS-SERVER]
    KALI[Kali Linux]
    VICTIM[Victim]

    INTERNET --> WAN
    WAN --> FW
    FW --> LAN
    FW --> DNSLAB
    LAN --> WEB
    DNSLAB --> DNS
    DNSLAB --> KALI
    DNSLAB --> VICTIM
```

Sơ đồ thể hiện mô hình dự kiến của môi trường thực hành.

### Bảng địa chỉ mạng

| Mạng | Network | Subnet |
|---|---|---|
| WAN | VMnet8 | 192.168.91.0/24 |
| LAN | VMnet1 | 192.168.56.0/24 |
| OPT1 | VMnet2 | 10.6.0.0/24 |
| OPT2 | VMnet3 | 172.16.6.0/24 |
| DNSLAB | VMnet4 | 10.9.0.0/24 |

### Cấu hình interface pfSense

| Interface | Network Port | Địa chỉ IP |
|---|---|---|
| WAN | em0 | 192.168.91.132/24 |
| LAN | em1 | 192.168.56.129/24 |
| OPT1 | em2 | Chưa cấu hình IP |
| OPT2 | em3 | Chưa cấu hình IP |
| DNSLAB | em4 | 10.9.0.1/24 |

## 5. Nội dung thực hành

### 5.1. Chuẩn bị môi trường

- Tạo snapshot để bảo vệ cấu hình máy ảo.
- Kiểm tra cấu hình máy chủ WEB-PROXY.
- Kiểm tra địa chỉ IP và bảng định tuyến.
- Kiểm tra các dịch vụ đang hoạt động.
- Tạo thư mục lưu trữ LAB 8 trên ổ đĩa D.

### 5.2. Xây dựng mạng DNSLAB

- Tạo mạng ảo VMnet4.
- Sử dụng subnet 10.9.0.0/24.
- Tắt DHCP của VMware trên VMnet4.
- Tắt Host Virtual Adapter trên VMnet4.
- Thêm Network Adapter 5 cho pfSense.
- Gán card mạng em4 cho interface DNSLAB.
- Cấu hình địa chỉ IP tĩnh 10.9.0.1/24.

### 5.3. Cấu hình Firewall

- Chặn lưu lượng IPv4 từ LAN đến DNSLAB.
- Giữ nguyên chính sách chặn mặc định trên WAN.
- Không cho phép truy cập trái phép vào DNSLAB.
- Bật ghi nhật ký cho quy tắc chặn LAN đến DNSLAB.

### 5.4. Tìm hiểu DNS Spoofing

- Phân tích cơ chế phân giải tên miền.
- Tìm hiểu sự khác biệt giữa hosts và DNS.
- Phân tích cấu trúc truy vấn và phản hồi DNS.
- Tìm hiểu phạm vi ảnh hưởng của DNS Spoofing.

### 5.5. Tìm hiểu DNS Cache Poisoning

- Tìm hiểu cơ chế lưu trữ DNS Cache.
- Phân tích vai trò của TTL.
- Phân tích ảnh hưởng đối với các client sử dụng chung resolver.
- Tìm hiểu các biện pháp phát hiện và phòng chống.

## 6. Tiến độ thực hành

- [x] Chuẩn bị môi trường thực hành.
- [x] Kiểm tra máy chủ WEB-PROXY.
- [x] Tạo thư mục lưu trữ LAB 8.
- [x] Tạo mạng ảo VMnet4.
- [x] Thêm card mạng cho pfSense.
- [x] Cấu hình interface DNSLAB.
- [x] Cấu hình địa chỉ IP 10.9.0.1/24.
- [x] Cấu hình Firewall Rules trên LAN.
- [x] Kiểm tra Firewall Rules trên WAN.
- [ ] Kiểm thử khả năng cô lập mạng DNSLAB.
- [ ] Cài đặt DNS-SERVER BIND9.
- [ ] Cấu hình DNS Client.
- [ ] Thực hành DNS Spoofing.
- [ ] Thực hành DNS Cache Poisoning.
- [ ] Kiểm thử các biện pháp phòng chống.
- [x] Trả lời câu hỏi phân tích.
- [ ] Hoàn thiện báo cáo thực hành.

## 7. Cấu trúc thư mục

```text
LAB8/
├── README.md
└── 11_CNPM1_LAB8_1150080005_NguyenHuuBinh.docx
```

Thư mục lưu trữ trên máy tính cá nhân:

```text
D:\LAB8
├── VMs
├── Resources
├── Screenshots
└── Report
```

## 8. Biện pháp bảo mật và phòng chống

- Triển khai và xác thực DNSSEC.
- Ngẫu nhiên hóa DNS Transaction ID và UDP Source Port.
- Giới hạn quyền truy vấn DNS đệ quy.
- Phân tách mạng thực hành khỏi mạng nội bộ.
- Cấu hình Firewall kiểm soát lưu lượng DNS.
- Cập nhật hệ điều hành và phần mềm DNS.
- Giám sát lưu lượng và nhật ký DNS.
- Xóa DNS Cache sai lệch sau khi thực hành.
- Thay đổi mật khẩu quản trị mặc định.
- Khôi phục cấu hình hệ thống sau khi hoàn thành bài.

## 9. Báo cáo thực hành

Báo cáo bao gồm hình ảnh minh chứng, nội dung cấu hình,
kết quả thực hành và câu hỏi phân tích.

[Báo cáo thực hành LAB 8](./11_CNPM1_LAB8_1150080005_NguyenHuuBinh.docx)

## 10. Kết luận

Bài thực hành giúp tìm hiểu nguyên lý hoạt động của DNS,
các nguy cơ giả mạo phản hồi DNS và đầu độc bộ nhớ đệm DNS.

Môi trường DNSLAB đã được xây dựng trên VMware Workstation
và cấu hình Firewall pfSense nhằm hạn chế ảnh hưởng đến
các hệ thống mạng khác.

Các nội dung kiểm thử và đánh giá kết quả sẽ được tiếp tục
cập nhật trong quá trình hoàn thiện bài thực hành.

## 11. Lưu ý

Toàn bộ nội dung thực hành chỉ phục vụ mục đích học tập,
nghiên cứu và kiểm thử an toàn thông tin trong môi trường
máy ảo được cấp phép.

Không thực hiện các kỹ thuật tấn công trên hệ thống thực tế
khi chưa được sự cho phép của chủ sở hữu.

---

**Sinh viên thực hiện:** Nguyễn Hữu Bình

**MSSV:** 1150080005

**Lớp:** CNPM1

**Copyright © 2026 Nguyễn Hữu Bình**
