package com.example.Curso_Java;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class CursoJavaApplication {

	public static void main(String[] args) {
		SpringApplication.run(CursoJavaApplication.class, args);
        System.out.println(new BCryptPasswordEncoder().encode("senha123"));
        System.out.println(new BCryptPasswordEncoder().encode("senha1234"));
	}

}
