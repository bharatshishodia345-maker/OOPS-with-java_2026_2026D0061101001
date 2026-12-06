package com.kiet.student;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StudentApplication {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentApplication.class);

    public static void main(String[] args) {
        ApplicationContext ac = SpringApplication.run(StudentApplication.class, args);
        System.out.println(ac.getBeanDefinitionCount() + " beans loaded.");
		String[] names = ac.getBeanDefinitionNames();
		for(int i = 0;i<names.length;i++){
			System.out.println(names[i]);
		}
    }

    @Bean
    CommandLineRunner runner() {
        return args -> {
            logger.info("KIET Student Management System Started");
            logger.info("Loading Student Data...");
            logger.info("Student Management REST API is Ready");
        };
    }
}