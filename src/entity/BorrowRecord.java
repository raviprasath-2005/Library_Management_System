package entity;

import java.time.LocalDate;

public class BorrowRecord {
	Book book;
	Member member;
	private LocalDate borrowDate;
	private LocalDate dueDate;
	private LocalDate returnDate;
	public BorrowRecord(Book book, Member member, LocalDate borrowDate, LocalDate dueDate) {
		this.book=book;
		this.member=member;
		this.borrowDate=borrowDate;
		this.dueDate=dueDate;
	}
	public LocalDate getReturnDate() {
		return returnDate;
	}
	public Book getBook() {
		return book;
	}
	public void setReturnDate(LocalDate returnDate) {
		this.returnDate=returnDate;
	}
	public LocalDate getDueDate() {
		return dueDate;
	}
	public LocalDate getBorrowDate() {
		return borrowDate;
	}
	public Member getMember() {
		return member;
	}
}
