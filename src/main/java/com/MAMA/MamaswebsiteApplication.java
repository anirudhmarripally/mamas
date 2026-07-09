package com.MAMA;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.MAMA.Util2.SecurityConfig;

import org.springframework.scheduling.annotation.EnableScheduling;

//import com.Util.SecurityConfig;

@SpringBootApplication
@Import(SecurityConfig.class)
@ComponentScan(basePackages = {"com.MAMA", "com.Util"})
@EnableScheduling
//@EnableCaching
public class MamaswebsiteApplication {

	public static void main(String[] args) {
		SpringApplication.run(MamaswebsiteApplication.class, args);
	}

}
