# Session 16 - Bài tập 1: Cấu hình Log Level phân biệt môi trường

Dự án áp dụng **Logback** và **Spring Profiles** để tách biệt cấp độ log giữa môi trường **Dev (`DEBUG`)** và **Production (`INFO`)**, tránh tình trạng tràn ổ cứng >10GB/ngày trên Production.

---

## 🛠️ Cấu hình 3 file YAML

### 1. `src/main/resources/application.yml` (Đã xóa `logging.level`)
```yaml
server:
  port: 8080

spring:
  application:
    name: quickbite-demo
  profiles:
    active: ${SPRING_PROFILES_ACTIVE:dev}
```

### 2. `src/main/resources/application-dev.yml`
```yaml
logging:
  level:
    root: DEBUG
    com.example: TRACE
```

### 3. `src/main/resources/application-prod.yml`
```yaml
logging:
  level:
    root: INFO
    com.example: INFO
```

---

## 🚀 Chạy kiểm chứng với Profile `prod`

```bash
# Chạy bằng JAR với profile prod:
java -jar build/libs/demo-1.0.0.jar --spring.profiles.active=prod

# Hoặc chạy bằng Gradle:
./gradlew bootRun --args='--spring.profiles.active=prod'
```

**Kết quả:** Console chỉ hiển thị log từ mức `INFO` trở lên, không còn xuất hiện log `DEBUG` / `TRACE`.

---

## 🖼️ Minh chứng hoàn thành (Proofs)

Các ảnh chụp màn hình minh chứng nằm trong `homework/session_16/exercise_01/`:
1. `spring_profiles_yaml_configs_proof.png`: Nội dung 3 file `application.yml`, `application-dev.yml`, `application-prod.yml`.
2. `spring_boot_dev_profile_debug_logs_proof.png`: Chạy profile `dev` hiển thị đầy đủ log `TRACE` và `DEBUG`.
3. `spring_boot_prod_profile_info_only_proof.png`: Chạy profile `prod` chỉ hiển thị `INFO`, `WARN`, `ERROR` (không có `DEBUG`).
