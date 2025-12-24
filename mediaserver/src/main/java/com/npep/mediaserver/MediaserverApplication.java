package com.npep.mediaserver;

import com.npep.mediaserver.dao.repositories.CreatorRepository;
import com.npep.mediaserver.dao.entities.CreatorEntity;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MediaserverApplication {

    public static void main(String[] args) {
        SpringApplication.run(MediaserverApplication.class, args);
    }

    @Bean
    CommandLineRunner initCreators(CreatorRepository repo) {
        return args -> {
            repo.save(new CreatorEntity(
                    "1",
                    "Assia",
                    "assia@example.com"
            ));
        };
    }
}
