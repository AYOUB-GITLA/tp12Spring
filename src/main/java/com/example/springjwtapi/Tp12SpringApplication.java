package com.example.springjwtapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class Tp12SpringApplication {

    //public static void main(String[] args) { SpringApplication.run(Tp12SpringApplication.class, args); }

    public static void main(String[] args) {
       /* System.out.println(
                new BCryptPasswordEncoder().encode("1234")
        );*/
        SpringApplication.run(Tp12SpringApplication.class, args);
    }
}
