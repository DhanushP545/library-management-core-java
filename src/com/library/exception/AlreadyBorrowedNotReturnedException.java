package com.library.exception;


@SuppressWarnings("serial")
public class AlreadyBorrowedNotReturnedException extends Exception{
	public AlreadyBorrowedNotReturnedException(String message) {
		super(message);
	}

}
