package com.learnlifeRwanda.blog;

import java.time.Instant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.learnlifeRwanda.blog.model.Post;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		//for testing purpose
		Post post = new Post(1L, "Our Trip to Musanze", "We had fun", "Musanze.jpg", Instant.now());
		Post second = new Post(2L, "Friday lunch", "We ate together", null, Instant.now());
		System.out.println("here is published time" +post.getPublishedAt());
		//System.out.println(post.getStory());
		//System.out.println(post.getTitle());
		//System.out.println(second.getPhotoFileName());
		
		
	}

}
