package com.library.model;

import java.util.ArrayList;
import java.util.List;



public class Member {
	private String id, name;
	private List<String> borrowedBooks;
	public Member(String id, String name, List<String> borrowedBooks) {
		this.id = id;
		this.name = name;
		this.borrowedBooks = borrowedBooks;
	}
	public String getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public List<String> getBorrowedBooksCopy() {
		return new ArrayList<>(borrowedBooks);
	}
	public void addBorrowedBook(String bid) {
		borrowedBooks.add(bid);
	}
	public void removeBorrowedBook(String bid) {
		borrowedBooks.remove(bid);
	}
}
