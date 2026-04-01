package ee.mainor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "ee.mainor")
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}