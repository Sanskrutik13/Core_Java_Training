package com.mmcoe.lib;

public class Book {
	private String title;
	private Member mbr;

	public Book(String title) {
		this.title = title;
	}

	public void issueBook(Member m)throws LibararyException {
		if (mbr == null) {
			mbr = m;
			m.setBook(this);
		}
		else {
			throw new LibararyException("Book is already issued");
		}
	}

	public void returnBook() {
		if (mbr != null) {
			mbr.setBook(null);
			mbr = null;
		}
	}

	@Override
	public String toString() {
		return "Book [title=" + title + "]";
	}

	public void status() {
		if (mbr == null)
			System.out.println(title + " not issued to any member");
		else
			System.out.println(title + " is issued to " + mbr);
	}
}




////product
//-name
//-price