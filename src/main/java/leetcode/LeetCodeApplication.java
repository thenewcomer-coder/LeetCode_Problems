package leetcode;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LeetCodeApplication {
    public static void main(String[] args) {
        SpringApplication.run(LeetCodeApplication.class, args);
    }

    @org.springframework.context.event.EventListener(org.springframework.boot.context.event.ApplicationReadyEvent.class)
    public void onApplicationReady(org.springframework.boot.context.event.ApplicationReadyEvent event) {
        String port = event.getApplicationContext().getEnvironment().getProperty("server.port");
        System.out.println("\n------------------------------------------------");
        System.out.println("LeetCode Application is running on port: " + port);
        System.out.println("------------------------------------------------\n");
    }
}
