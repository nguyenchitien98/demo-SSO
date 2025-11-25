package com.example.backend_app2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = { 
        org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration.class
})
public class BackendApp2Application {

	public static void main(String[] args) {
		SpringApplication.run(BackendApp2Application.class, args);
	}

}
