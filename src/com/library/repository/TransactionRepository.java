package com.library.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import com.library.model.Transaction;

public class TransactionRepository {
	private static Map<String, Transaction> transactions = new HashMap<>();
	public static void loadTransactions() {
		BufferedReader br = null;
		try {
			br = new BufferedReader(new FileReader("data/transactions.txt"));
			String line;
			while((line=br.readLine())!=null) {
				String[] parts = line.split(",");
				if(parts.length<4)continue; //not 5 because return date 
				String tid = parts[0];
				String bid = parts[1];
				String mid = parts[2];
				LocalDate issueDate = LocalDate.parse(parts[3]);
				LocalDate returnDate = null;
				if(parts.length==5) {
					returnDate = LocalDate.parse(parts[4]);
				}
				Transaction t = new Transaction(tid, bid, mid, issueDate, returnDate);
				transactions.put(tid, t);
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
	public static void writeTransactions() {
		BufferedWriter bw = null;
		try {
			bw = new BufferedWriter(new FileWriter("data/transactions.txt"));
			for(Transaction t: transactions.values()) {
				StringBuilder sb = new StringBuilder(t.getTid()+","+t.getBid()+","+t.getMid()+","+t.getIssueDate());
				if(t.getReturnDate()!=null) {
					sb.append("," + t.getReturnDate().toString());
				}
				bw.write(sb.toString());
				bw.newLine();
			}
		}catch(IOException e) {
			e.printStackTrace();
		}finally {
			try {
				if(bw!=null) bw.close();
			}catch(IOException e) {
				e.printStackTrace();
			}
		}
	}
	public static Map<String, Transaction> getTransactionsCopy(){return new HashMap<>(transactions);}
	public static boolean hasActiveTransaction(String BookId, String MemberId) {
		for(Transaction t : transactions.values()) {
			if(t.getMid().equals(MemberId) && t.getBid().equals(BookId)) return true;
		}
		return false;
	}
	public static String findActiveTransaction(String BookId, String MemberId) {
		for(Transaction t : transactions.values()) {
			if(t.getMid().equals(MemberId) && t.getBid().equals(BookId) && t.getReturnDate()==null) return t.getTid();
		}
		return null;
	}
	public static Transaction findById(String id) {
		return transactions.get(id);
	}
	public static void saveTransaction(Transaction t) {
		transactions.put(t.getTid(), t);
	}
	public static boolean exists(String id) {
		return transactions.containsKey(id);
	}

}
