package com.library.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.library.model.Member;

public class MemberRepository {
	private static Map<String, Member> members = new HashMap<>();
	public static void loadMembers() {
		BufferedReader br = null;
		try {
			br = new BufferedReader(new FileReader("data/members.txt"));
			String line;
			while((line = br.readLine())!=null) {
				String[] parts = line.split(",");
				if(parts.length<2) continue;
				String id = parts[0];
				String name = parts[1];
				List<String> borrowedBooks = new ArrayList<>();
				for(int i=2; i<parts.length; i++) borrowedBooks.add(parts[i]);
				Member m = new Member(id,name,borrowedBooks);
				members.put(id,m);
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
	public static void writeMembers() {
		BufferedWriter bw = null;
		try {
			bw = new BufferedWriter(new FileWriter("data/members.txt"));
			for(Member m : members.values()) {
				StringBuilder sb = new StringBuilder(m.getId() + "," + m.getName());
				List<String> books = m.getBorrowedBooksCopy();
				for(int i=0; i<books.size(); i++) {
					sb.append("," + books.get(i));
				}
				bw.write(sb.toString());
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
	public static Map<String, Member> getMembersCopy(){
		return new HashMap<>(members);
	}
	public static Member findById(String id) {
		return members.get(id);
	}
	public static void saveMember(Member m) {
		members.put(m.getId(), m);
	}
	public static boolean exists(String id) {
		return members.containsKey(id);
	}
}
