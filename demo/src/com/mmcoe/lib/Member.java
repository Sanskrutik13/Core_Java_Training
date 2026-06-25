package com.mmcoe.lib;

public class Member {
	private String name;
	private Book bk;

	public Member(String name) {
		this.name = name;
	}

	public void setBook(Book bk) {
		this.bk = bk;
	}

	public Book getBook() {
		return bk;
	}

	@Override
	public String toString() {
		return "Member [name=" + name + "]";
	}

	public void status() {
		if (bk == null)
			System.out.println(name + " has not issued any book");
		else
			System.out.println(name + " has issued " + bk);
	}
}