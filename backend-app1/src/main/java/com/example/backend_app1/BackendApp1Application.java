package com.example.backend_app1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = { 
        org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration.class
})
public class BackendApp1Application {

	public static void main(String[] args) {
		SpringApplication.run(BackendApp1Application.class, args);
	}

}
