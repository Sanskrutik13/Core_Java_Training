package com.mmcoe.lib;

public class TestLibrary {
	public static void main(String[] args) {
		Book b1 = new Book("The Alchemist");
		Book b2 = new Book("Kite Runner");

		Member m1 = new Member("George");
		Member m2 = new Member("Martha");

		b1.status();
		m1.status();

		try {
			b1.issueBook(m1);
			b2.issueBook(m2);
		} catch (LibararyException e) {
			
//			e.printStackTrace();
			System.out.println(e.getMessage());
		}
		

		b1.status();
		m1.status();
		b2.status();
		m2.status();

		b1.returnBook();

		b1.status();
		m1.status();
	}
}