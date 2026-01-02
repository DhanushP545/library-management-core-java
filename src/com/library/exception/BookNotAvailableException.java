package com.library.exception;

@SuppressWarnings("serial")
public class BookNotAvailableException extends Exception{

	public BookNotAvailableException(String id) {
		super(id+" Book not available");
	}
}
