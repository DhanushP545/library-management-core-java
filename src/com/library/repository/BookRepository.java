package com.library.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.library.model.Book;
public class BookRepository {
	private static Map<String, Book> books = new HashMap<>();
	public static void loadBooks() {
		BufferedReader br = null;
		try {
			br = new BufferedReader(new FileReader("data/books.txt"));
			String line;
			while((line = br.readLine())!=null) {
				String[] parts = line.split(",");
				if(parts.length!=4)continue;
				String id = parts[0];
				String title = parts[1];
				String author = parts[2];
				int copies = Integer.parseInt(parts[3]);
				
				Book b = new Book(id, title, author, copies);
				books.put(id,b);	
			}
		}catch(IOException e) {
			e.printStackTrace();
		}finally {
			try {
				if(br!=null)br.close();
			}catch(IOException e) {
				e.printStackTrace();
			}
		}
	}
	public static void writeBooks() {
		BufferedWriter bw = null;
		try {
			bw = new BufferedWriter(new FileWriter("data/books.txt"));
			for(Book book: books.values()) {
				String line;
				line = book.getId()+","+book.getTitle() + "," + book.getAuthor() + "," + book.getAvailableCopies();
				bw.write(line);
				bw.newLine();
			}
		}catch(IOException e) {
			e.printStackTrace();
		}finally {
			try {
				if(bw!=null)bw.close();
			}catch(IOException e) {
				e.printStackTrace();
			}
		}
	}
	public static Map<String,Book> getBooksCopy(){
		return new HashMap<>(books);
	}
	public static Book findById(String id) {
		return books.get(id);
	}
	public static void saveBook(Book b) {
		books.put(b.getId(), b);
	}
	public static boolean exists(String id) {
		return books.containsKey(id);
	}
}
