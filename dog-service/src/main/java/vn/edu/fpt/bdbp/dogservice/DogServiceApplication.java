package vn.edu.fpt.bdbp.dogservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Entry point của dog-service (quản lý chó, cặp đôi, ảnh). */
@SpringBootApplication
public class DogServiceApplication {

    /** Chạy ứng dụng Spring Boot. */
    public static void main(String[] args) {
        SpringApplication.run(DogServiceApplication.class, args);
    }

}
