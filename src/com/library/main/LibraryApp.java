package com.library.main;

import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Transaction;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import com.library.repository.TransactionRepository;
import com.library.service.LibraryService;

import java.util.Map;
import java.util.Scanner;

public class LibraryApp {
	public static void main(String args[]) {
		BookRepository.loadBooks();
		MemberRepository.loadMembers();
		TransactionRepository.loadTransactions();
		
		Scanner sc = new Scanner(System.in);
		System.out.printf("Select valid option:\n"
				+ "1.Add Book\n"
				+ "2.Register Member\n"
				+ "3.Issue Book\n"
				+ "4.Return Book\n"
				+ "5.View Books\n"
				+ "6.View Members\n"
				+ "7.View Transaction History\n"
				+ "8.Exit\n");
		int option;
		do {
			System.out.println("Enter option 1-8: ");
			option = sc.nextInt();
			sc.nextLine();
			switch(option) {
			case 1:
				System.out.println("ADD NEW BOOK");
				System.out.print("Enter Title: "); 
				String title = sc.nextLine();
				System.out.print("Enter Author: "); 
				String author = sc.nextLine();
				System.out.print("Enter Available copies: "); 
				int availableCopies = sc.nextInt();
				sc.nextLine();
				
				LibraryService.addBook(title,author,availableCopies);
				System.out.println("Book added successfully");
				break;
			case 2:
				System.out.println("REGISTER NEW MEMBER");
				System.out.print("Enter Name: ");
				String name = sc.nextLine();
				
				String id = LibraryService.registerMember(name);
				System.out.printf("Member registered successfully. Id : %s\n",id);
				break;
			case 3:
				System.out.println("ISSUE BOOK");
				System.out.println("Enter Book ID: ");
				String bid = sc.next();
				System.out.println("Enter Member ID: ");
				String mid = sc.next();
				try {
					LibraryService.issueBook(bid, mid);
					System.out.println("Book Issued Successfully.");
				}catch(Exception e){
					System.out.println(e.getMessage());
				}
				break;
			case 4:
				System.out.println("RETURN BOOK");
				System.out.println("Enter Book ID: ");
				String bookId = sc.next();
				System.out.println("Enter Member ID: ");
				String memberId = sc.next();
				try {
					LibraryService.returnBook(bookId, memberId);
					System.out.println("Book Issued Successfully.");
				}catch(Exception e){
					System.out.println(e.getMessage());
				}
				break;
			case 5:
				System.out.println("VIEW BOOKS");
				Map<String, Book> books = BookRepository.getBooksCopy();
				System.out.printf("%-13s %-30s %-30s %-10s\n", "ID", "TITLE", "AUTHOR", "Copies");

				for(Book b:books.values()) {
					System.out.printf("%-13s %-30s %-30s %-10d\n",b.getId(),b.getTitle(),b.getAuthor(),b.getAvailableCopies());
				}
				break;
			case 6:
				System.out.println("VIEW MEMBERS");
				Map<String, Member> members = MemberRepository.getMembersCopy();
				System.out.printf("%-7s %-10s %-13s\n", "ID", "Name", "Borrowed Books");

				for(Member m:members.values()) {
					System.out.printf("%-7s %-10s",m.getId(),m.getName());
					System.out.println(m.getBorrowedBooksCopy());
				}
				break;
			case 7:
				System.out.println("TRANSACTION HISTORY");
				Map<String, Transaction> transactions = TransactionRepository.getTransactionsCopy();
				System.out.printf("%-9s %-9s %-9s %-12s %-12s\n","T-ID", "BookId", "MemberId","IssueDate", "ReturnDate");
				for(Transaction t: transactions.values()) {
					String rd = (t.getReturnDate() == null) ? "NOT RETURNED" : t.getReturnDate().toString();
					System.out.printf("%-9s %-9s %-9s %-12s %-12s\n", t.getTid(), t.getBid(), t.getMid(), t.getIssueDate().toString(), rd);
				}
				break;
			case 8:
				System.out.println("Exiting Program..");
				break;
			default:
				if(!(option>0 && option<9)){
					System.out.println("Invalid Option");
				}			
			}
		}while(option!=8);
		sc.close();
		
	}

}
