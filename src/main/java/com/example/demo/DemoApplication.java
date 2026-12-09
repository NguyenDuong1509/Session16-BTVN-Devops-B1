package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) {
        log.trace("[TRACE] Chi tiet SQL/HTTP payload noi bo (chi hien o DEV)");
        log.debug("[DEBUG] Thong tin go loi chi tiet (chi hien o DEV)");
        log.info("[INFO] Ung dung da khoi dong thanh cong!");
        log.warn("[WARN] Canh bao tai nguyen he thong gan dat nguong");
        log.error("[ERROR] Loi nghiem trong can xu ly ngay");
    }
}
