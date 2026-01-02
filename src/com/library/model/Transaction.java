package com.library.model;

import java.time.LocalDate;

import com.library.util.IdGenerator;

public class Transaction {
	private String tid, bid, mid;
	private LocalDate issueDate, returnDate;
	public Transaction(String bid, String mid, LocalDate issueDate) {
		this.tid = "T"+Integer.toString(IdGenerator.StringGenerate());
		this.bid = bid;
		this.mid = mid;
		this.issueDate = issueDate;
	}
	public Transaction(String tid, String bid, String mid, LocalDate issueDate, LocalDate returnDate ) {
		this.tid = tid;
		this.bid = bid;
		this.mid = mid;
		this.issueDate = issueDate;
		this.returnDate = returnDate;
	}
	public void setReturnDate(LocalDate returnDate) {
		this.returnDate = returnDate;
	}
	public String getTid() { return tid;}
	public String getBid() { return bid;}
	public String getMid() { return mid;}
	public String getIssueDate() {return issueDate.toString();}
	public LocalDate getReturnDate() {return returnDate;}
	
}
