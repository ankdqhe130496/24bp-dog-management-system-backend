package vn.edu.fpt.bdbp.authservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication(scanBasePackages = {
        "vn.edu.fpt.bdbp.authservice",
        "vn.edu.fpt.bdbp.common"
})
public class AuthServiceApplication {

    public static void main(String[] args) {
    
        SpringApplication.run(AuthServiceApplication.class, args
        );
    }

}
