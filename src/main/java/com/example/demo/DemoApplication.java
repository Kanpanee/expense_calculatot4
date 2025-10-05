package com.example.demo;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) { SpringApplication.run(DemoApplication.class, args); }

    @Bean
    CommandLineRunner init(UserRepository repo, PasswordEncoder pe) {
        return args -> {
            if (repo.findByUsername("admin") == null) {
                User u = new User();
                u.setUsername("admin");
                u.setPassword(pe.encode("123456")); // รหัสผ่านเข้ารหัส
                repo.save(u);
            }
        };
    }
}
