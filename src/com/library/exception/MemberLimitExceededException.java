package com.library.exception;

@SuppressWarnings("serial")
public class MemberLimitExceededException extends Exception{
	public MemberLimitExceededException(String message) {
		super(message);
	}

}
