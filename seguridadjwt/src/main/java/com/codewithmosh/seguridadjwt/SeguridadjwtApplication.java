package com.codewithmosh.seguridadjwt;

import com.codewithmosh.seguridadjwt.Models.Usuarios;
import com.codewithmosh.seguridadjwt.Repository.UsuarioRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class SeguridadjwtApplication {

    public static void main(String[] args) {
        SpringApplication.run(SeguridadjwtApplication.class, args);
    }
    @Bean
    CommandLineRunner init(UsuarioRepo repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByUsername("carlos").isEmpty()) {
                Usuarios user = new Usuarios();
                user.setUsername("carlos");
                user.setPassword(encoder.encode("123456"));
                user.setRol("USER");
                repo.save(user);
            }
        };
    }


}
