package de.ait.training.config;

import de.ait.training.enums.RoleStatus;
import de.ait.training.model.User;
import de.ait.training.repository.HotelUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class InitData {

    @Bean
    CommandLineRunner initCommandLineRunner(HotelUserRepository repository,
                                            PasswordEncoder encoder) {
        return args -> {
            if(repository.count() == 0) {
                User user = new User("user", encoder.encode("user123"), RoleStatus.CUSTOMER);
                User admin = new User("admin", encoder.encode("admin123"), RoleStatus.ADMIN );

                repository.save(user);
                repository.save(admin);
            }
        };

    }
}