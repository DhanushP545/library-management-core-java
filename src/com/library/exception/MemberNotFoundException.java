package com.library.exception;

@SuppressWarnings("serial")
public class MemberNotFoundException extends Exception{
	public MemberNotFoundException(String id) {
		super(id+" Member not found");
	}
}
