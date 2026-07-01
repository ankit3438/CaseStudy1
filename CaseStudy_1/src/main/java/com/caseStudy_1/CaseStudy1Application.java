package com.caseStudy_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class CaseStudy1Application {

	public static void main(String[] args) {
		SpringApplication.run(CaseStudy1Application.class, args);
	}

}
