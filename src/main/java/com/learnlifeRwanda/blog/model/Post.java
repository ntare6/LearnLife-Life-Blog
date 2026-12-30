package com.learnlifeRwanda.blog.model;

//necessary import

import java.time.Instant;

public class Post {
	private final Long id;
	private String title;
	private String story;
	private String photoFileName;
	private final Instant publishedAt;

	public Post(Long id, String title, String story, String photoFileName, Instant publishedAt) {
       //this.id is for blank and id is the value
		this.id = id;
		this.title = title;
		this.story = story;
		this.photoFileName = photoFileName;
		this.publishedAt = publishedAt;

	}

	public String getTitle() {
		return title;
	}

	public String getStory() {
		return story;
	}

	public Long getId() {
		return id;
	}

	public String getPhotoFileName() {
		return photoFileName;
	}

	

	public Instant getPublishedAt() {
		return publishedAt;
	}
	
	

}
