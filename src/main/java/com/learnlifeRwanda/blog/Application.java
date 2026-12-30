package com.learnlifeRwanda.blog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		Post post = new Post(1L, "Our Trip to Musanze", "we enjoyed our trip to Musanze");
		
		System.out.println(post.getTitle());
		System.out.println(post.getStory());
		
	}

}
