# LAB 9 – REMOTE DNS CACHE POISONING
| Thông tin | Nội dung |
|---|---|
| Họ và tên | Nguyễn Hữu Bình |
| MSSV | 1150080005 |
| Lớp | 11_CNPM1 |
| Môn học | An toàn và bảo mật hệ thống thông tin |
| Giảng viên | Huỳnh Phạm Trọng |
| Bài thực hành | LAB 9 – Remote DNS Cache Poisoning |
| Ngày thực hành | 08/12/2026 |

## 2. Mục tiêu bài thực hành

- Phân biệt Local DNS Spoofing và Remote DNS Cache Poisoning.
- Tách ATTACKER khỏi mạng DNSLAB.
- Tìm hiểu Transaction ID, UDP source port và DNS cache.
- Tìm hiểu vai trò của bản ghi NS và Glue A.
- Mô phỏng DNS Cache Poisoning trong môi trường kiểm thử.
- Khôi phục và tăng cường bảo mật DNS Resolver.

## 3. Mô hình mạng

| Thành phần | Mạng ảo | Địa chỉ mạng |
|---|---|---|
| WAN | VMnet8 | 192.168.91.0/24 |
| MGMT | VMnet1 | 192.168.56.0/24 |
| LAN-DOMAIN | VMnet2 | 10.6.0.0/24 |
| DMZ | VMnet3 | 172.16.6.0/24 |
| DNSLAB | VMnet4 | 10.9.0.0/24 |
| ATTACKNET | VMnet5 | 10.10.0.0/24 |

### Địa chỉ IP các thiết bị

| Thiết bị | Địa chỉ IP |
|---|---|
| pfSense MGMT | 192.168.56.129 |
| pfSense ATTACKNET | 10.10.0.1 |
| Kali Linux | 10.10.0.200 |
| DNS-SERVER | 10.9.0.10 |
| VICTIM | 10.9.0.100 |
| AUTH-DNS | 172.16.6.20 |
| DMZ-WEB | 172.16.6.10 |

## 4. Nội dung báo cáo

1. Môi trường và địa chỉ IP.
2. Baseline.
3. Chứng minh attacker không sniff DNSLAB.
4. Remote poisoning – log PENDING/HIT/CACHE.
5. Packet capture.
6. Kết quả Victim sau poison.
7. Restore + hardening.
8. Trả lời 12 câu hỏi phân tích.

## 5. Kết quả đã xác nhận

- Tạo mạng ATTACKNET riêng biệt.
- Cấu hình interface ATTACKNET trên pfSense.
- Chuyển Kali sang VMnet5.
- Cấu hình địa chỉ IPv4 tĩnh cho Kali.
- Kiểm tra cách ly mạng và Internet.
- Firewall ghi nhận 8 bản ghi chặn ICMP bằng Default deny rule IPv4.
- Hoàn thành phần trả lời 12 câu hỏi phân tích.

## 6. Biện pháp bảo mật

- DNSSEC validation.
- UDP source-port randomization.
- Transaction ID randomization.
- Recursion ACL.
- Firewall segmentation.
- Bailiwick checking.
- Cập nhật và giám sát DNS Resolver.

## 7. Tài liệu báo cáo

- Báo cáo thực hành LAB 9.
- [Mẫu báo cáo LAB 9](./LAB9_MauBaoCao.docx).

## 8. Kết luận

Bài thực hành giúp tìm hiểu nguyên lý Remote DNS Cache Poisoning, vai trò của việc phân tách mạng và các biện pháp bảo vệ DNS Resolver.

## 9. Lưu ý

Bài thực hành chỉ phục vụ mục đích học tập và nghiên cứu an toàn thông tin trong môi trường mạng ảo được kiểm soát.

Tên bài tập trên Google Classroom là LAB 9, mặc dù tài liệu hướng dẫn gốc sử dụng tên LAB 10.

