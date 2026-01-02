package com.library.model;


public class Book {
	private String id, title, author;
	private int availableCopies;
	public Book(String id, String title, String author, int availableCopies) {
		this.id = id;
		this.title = title;
		this.author = author;
		this.availableCopies = availableCopies;
		
	}
	public String getId() {
		return id;
	}
	public String getTitle() {
		return title;
	}
	public String getAuthor() {
		return author;
	}
	public int getAvailableCopies() {
		return availableCopies;
	}
	public void setId(String id) {
		this.id = id;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public void setAvailableCopies(int copies) {
		 this.availableCopies = copies;
	}
	
}
