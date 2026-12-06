package com.domain;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.domain.utils.AuditorAwareImpl;

@SpringBootApplication
@EnableScheduling 
@EnableCaching 
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class HadistapiApplication {

	public static void main(String[] args) {
		SpringApplication.run(HadistapiApplication.class, args);
	}

	@Bean 
	public ModelMapper modelMapper(){
		return new ModelMapper();
	}

	@Bean
	public AuditorAware<String> auditorAware(){
		return new AuditorAwareImpl();
	}

}
