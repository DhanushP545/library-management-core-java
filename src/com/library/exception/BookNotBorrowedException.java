package com.library.exception;

@SuppressWarnings("serial")
public class BookNotBorrowedException extends Exception{
	public BookNotBorrowedException(String message) {
		super(message);
	}

}
