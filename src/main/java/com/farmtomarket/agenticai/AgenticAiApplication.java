package com.farmtomarket.agenticai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.farmtomarket.agenticai.model")
@EnableJpaRepositories("com.farmtomarket.agenticai.repository")
public class AgenticAiApplication {
	public static void main(String[] args) {
        SpringApplication.run(AgenticAiApplication.class, args);
    }

}
