package com.tinyurl.tinyurl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



@SpringBootApplication
public class TinyurlApplication {

	public static void main(String[] args) {
		System.out.println("loded");
		SpringApplication.run(TinyurlApplication.class, args);
	}

}
