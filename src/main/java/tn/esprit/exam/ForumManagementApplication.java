package tn.esprit.exam;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
//@EnableAspectJAutoProxy
public class ForumManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(ForumManagementApplication.class, args);
    }

}
