package re.bt2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import re.bt2.service.ProductService;

@SpringBootApplication
public class JwsSs7Bt2Application implements CommandLineRunner {

    @Autowired
    private ProductService productService;

    public static void main(String[] args) {
        SpringApplication.run(JwsSs7Bt2Application.class, args);
    }

    @Override
    public void run(String... args) {

        productService.addProduct("IPhone 17");
    }
}