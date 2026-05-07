package com.lms.careermnds;

import com.lms.tests.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.data.redis.autoconfigure.DataRedisAutoConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication(scanBasePackages = {"com.lms.tests"}, exclude = {DataRedisAutoConfiguration.class})
@Slf4j
public class CareermndsApplication {

	@Autowired
	private Student student;

	public static void main(String[] args) {
		SpringApplication.run(CareermndsApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
		log.debug(student.toString());
		log.warn("Deprecated: Support for this application is stopped after 1 month: 24 June, 2026");
		log.info("Deleted Student 1024 in table students");
		try {
			int x = 0;
			int y = 12/x;
		} catch (Exception e) {
			log.error(e.toString());
		}
		return args -> {
//			System.out.println("Beans provided by Spring Boot:");
//			Arrays.stream(ctx.getBeanDefinitionNames())
//					.sorted()
//					.forEach(System.out::println);
		};

	}

}
