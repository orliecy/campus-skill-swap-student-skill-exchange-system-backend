package com.campusskillswap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.campusskillswap.repository")
@EntityScan(basePackages = "com.campusskillswap.domain")
public class CampusSkillSwapStudentSkillExchangeSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(CampusSkillSwapStudentSkillExchangeSystemApplication.class, args);
	}

}
