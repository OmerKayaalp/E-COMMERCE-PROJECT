package com.omerkayaalp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import com.omerkayaalp.model.User;

@EntityScan(basePackages = "com.omerkayaalp")
@SpringBootApplication
public class OopodevApplication {

	public static void main(String[] args) {
		SpringApplication.run(OopodevApplication.class, args);
		
	}

}
