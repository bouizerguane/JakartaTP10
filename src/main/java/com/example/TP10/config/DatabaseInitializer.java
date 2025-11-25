package com.example.TP10.config;

import com.example.TP10.entities.AppUser;
import com.example.TP10.entities.Role;
import com.example.TP10.repositories.AppUserRepository;
import com.example.TP10.repositories.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DatabaseInitializer {

    @Bean
    CommandLineRunner init(RoleRepository roleRepo, AppUserRepository userRepo, BCryptPasswordEncoder encoder) {
        return args -> {
            // Vérifier si les données existent déjà
            if (roleRepo.count() == 0) {
                Role adminRole = roleRepo.save(new Role(null, "ROLE_ADMIN", null));
                Role userRole = roleRepo.save(new Role(null, "ROLE_USER", null));

                AppUser admin = new AppUser(null, "admin", encoder.encode("1234"), true, List.of(adminRole, userRole));
                AppUser user = new AppUser(null, "user", encoder.encode("1111"), true, List.of(userRole));

                userRepo.saveAll(List.of(admin, user));

                System.out.println("Données initiales créées avec succès !");
            } else {
                System.out.println("Données déjà existantes");
            }
        };
    }
}