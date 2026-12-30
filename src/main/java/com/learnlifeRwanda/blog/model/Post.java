package com.learnlifeRwanda.blog.model;

public class Post {
	private final Long id;
	private String title;
	private String story;

	public Post(Long id, String title, String story) {
       //this.id is for blank and id is the value
		this.id = id;
		this.title = title;
		this.story = story;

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

}
