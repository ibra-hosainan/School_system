package com.example.school_system;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;

@SpringBootApplication
public class SchoolSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(SchoolSystemApplication.class, args);
	}

	@Bean
	public CommandLineRunner checkConnection(DataSource dataSource) {
		return args -> {
			try (var connection = dataSource.getConnection()) {
				System.out.println("✅ Database Connection Successful!");
				System.out.println("Connected to: " + connection.getMetaData().getDatabaseProductName());
			} catch (Exception e) {
				System.out.println("❌ Database Connection Failed: " + e.getMessage());
			}
		};
	}
}
