# BÁO CÁO PHÂN TÍCH: CẤU HÌNH LOG LEVEL THEO SPRING PROFILES (DEV vs PROD)

## 1. Thứ tự các cấp độ Log trong Logback / SLF4J

Thứ tự từ chi tiết nhất đến nghiêm trọng nhất:
```text
TRACE  <  DEBUG  <  INFO  <  WARN  <  ERROR
```
- Khi đặt ngưỡng là **`DEBUG`**: Hệ thống in ra `DEBUG`, `INFO`, `WARN`, `ERROR`.
- Khi đặt ngưỡng là **`TRACE`**: Hệ thống in ra **tất cả** (bao gồm cả dữ liệu nhạy cảm như SQL query parameter, HTTP headers, vòng lặp nội bộ) → dễ sinh **>10GB log/ngày** và làm đầy ổ cứng Production.
- Khi đặt ngưỡng là **`INFO`**: Hệ thống chỉ in từ mức `INFO` trở lên (`INFO`, `WARN`, `ERROR`), bỏ qua hoàn toàn `TRACE` và `DEBUG`.

---

## 2. Phân tách cấu hình bằng Spring Profiles

### 2.1. `src/main/resources/application.yml` (File chung)
- **Đã xóa** hoàn toàn khối `logging.level` bị fix cứng.
- Chỉ giữ các cấu hình dùng chung cho mọi môi trường (`server.port`, `spring.application.name`).

### 2.2. `src/main/resources/application-dev.yml` (Môi trường Dev)
```yaml
logging:
  level:
    root: DEBUG
    com.example: TRACE
```
- Giúp lập trình viên đọc được chi tiết từng bước xử lý khi debug trên máy cá nhân hoặc môi trường Dev.

### 2.3. `src/main/resources/application-prod.yml` (Môi trường Production)
```yaml
logging:
  level:
    root: INFO
    com.example: INFO
```
- Giới hạn toàn bộ hệ thống (`root`) và code dự án (`com.example`) ở mức **`INFO`**, ngăn chặn tình trạng tràn ổ đĩa trên server Production.

---

## 3. Kiểm chứng khi chạy với profile `prod`

Khi khởi chạy ứng dụng với `--spring.profiles.active=prod`:
1. Spring Boot nạp `application.yml` trước, sau đó nạp đè cấu hình từ `application-prod.yml`.
2. Trên console **chỉ xuất hiện các dòng `[INFO]`, `[WARN]`, `[ERROR]`**.
3. Toàn bộ log `[TRACE]` và `[DEBUG]` đều bị lọc bỏ hoàn toàn, không còn rác hệ thống.
