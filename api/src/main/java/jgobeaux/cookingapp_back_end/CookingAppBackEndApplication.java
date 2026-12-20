package jgobeaux.cookingapp_back_end;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class CookingAppBackEndApplication {

    public static void main(String[] args) {
        SpringApplication.run(CookingAppBackEndApplication.class, args);
    }


}
