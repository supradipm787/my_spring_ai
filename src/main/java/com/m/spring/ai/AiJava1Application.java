package com.m.spring.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AiJava1Application implements org.springframework.boot.CommandLineRunner {

	@Autowired
	ChatClient.Builder builder;
	
	public static void main(String[] args) {
		SpringApplication.run(AiJava1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var chatClient = builder.build();
		var prompt = chatClient.prompt("Breif about Springboot AI in couple of lines");
		var response = prompt.call().content();
		IO.println(response);
		
	}

}
