package atu.ie.week10;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Week10Application {
    @FeignClient(name="reservation-services", url="http://localhost:8081")

    public static void main(String[] args) {
        SpringApplication.run(Week10Application.class, args);
    }

}
