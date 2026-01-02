package com.library.service;

import java.time.LocalDate;
import java.util.ArrayList;

import com.library.exception.AlreadyBorrowedNotReturnedException;
import com.library.exception.BookNotAvailableException;
import com.library.exception.BookNotBorrowedException;
import com.library.exception.MemberLimitExceededException;
import com.library.exception.MemberNotFoundException;
import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Transaction;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import com.library.repository.TransactionRepository;
import com.library.util.IdGenerator;

public class LibraryService {
	public static void addBook(String title, String author, int availableCopies) {
		if(title == null || title.trim().isEmpty() || author == null || author.trim().isEmpty()) {
			throw new IllegalArgumentException("Title/Author cannot be empty.");
		}
		if(availableCopies<0) {
			throw new IllegalArgumentException("Copies cannot be negative.");
		}
		String id;
		do {
			id = "BK"+Integer.toString(IdGenerator.StringGenerate());
		}while(BookRepository.exists(id));
		Book book = new Book(id, title, author, availableCopies);
		BookRepository.saveBook(book);
		BookRepository.writeBooks();
		
	}
	public static String registerMember(String name){
		if(name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Name cannot be empty.");
		}
		String id;
		do {
			id = "M"+Integer.toString(IdGenerator.StringGenerate());
		}while(MemberRepository.exists(id));
		Member member = new Member(id, name, new ArrayList<>());
		MemberRepository.saveMember(member);
		return member.getId();
	}
	public static void issueBook(String BookId, String MemberId) throws BookNotAvailableException, MemberNotFoundException, MemberLimitExceededException, AlreadyBorrowedNotReturnedException{
		if(!BookRepository.exists(BookId)) {
			throw new BookNotAvailableException(BookId);
		}
		Book b = BookRepository.findById(BookId);
		if(b.getAvailableCopies()==0) {
			throw new BookNotAvailableException(BookId);
		}
		if(!MemberRepository.exists(MemberId)) {
			throw new MemberNotFoundException(MemberId);
		}
		if(TransactionRepository.hasActiveTransaction(BookId, MemberId)) {
			throw new AlreadyBorrowedNotReturnedException("This member has borrowed this book, but didn't return.");
		}
		Member m = MemberRepository.findById(MemberId);
		if(m.getBorrowedBooksCopy().size()>=3) {
			throw new MemberLimitExceededException(">3 books cannot be borrowed");
		}
		String tid;
		do {
			tid = "T" + Integer.toString(IdGenerator.StringGenerate());
		}while(TransactionRepository.exists(tid));
		Transaction transaction = new Transaction(tid, BookId, MemberId, LocalDate.now(),null);
		TransactionRepository.saveTransaction(transaction);
		b.setAvailableCopies(b.getAvailableCopies()-1);
		m.addBorrowedBook(BookId);
		BookRepository.writeBooks();
		MemberRepository.writeMembers();
		TransactionRepository.writeTransactions();
	}
	public static void returnBook(String BookId, String MemberId) throws BookNotAvailableException, MemberNotFoundException, BookNotBorrowedException {
		if(!BookRepository.exists(BookId)) {
			throw new BookNotAvailableException(BookId);
		}
		Book b = BookRepository.findById(BookId);
		if(!MemberRepository.exists(MemberId)) {
			throw new MemberNotFoundException(MemberId);
		}
		Member m = MemberRepository.findById(MemberId);
		String tid = null;
		if((tid=TransactionRepository.findActiveTransaction(BookId, MemberId))==null) {
			throw new BookNotBorrowedException("This member has not borrowed this book.");
		}
		Transaction t = TransactionRepository.findById(tid);
		t.setReturnDate(LocalDate.now());
		b.setAvailableCopies(b.getAvailableCopies()+1);
		m.removeBorrowedBook(BookId);
		TransactionRepository.saveTransaction(t);
	    BookRepository.saveBook(b);
	    MemberRepository.saveMember(m);
		BookRepository.writeBooks();
		MemberRepository.writeMembers();
		TransactionRepository.writeTransactions();
	}
	
}
