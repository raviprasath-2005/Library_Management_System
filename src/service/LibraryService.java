package service;

import java.io.Reader;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import entity.Book;
import entity.BorrowRecord;
import entity.Member;
import java.util.Scanner;
public class LibraryService {
	private Map<String, Book> books = new HashMap<>();
	private Map<String, Member> members = new HashMap<>();
	private List<BorrowRecord> borrowRecords = new ArrayList<>();
	public void addBook() {
		Scanner reader=new Scanner(System.in);
		System.out.println("Enter bookId: ");
		String bookId=reader.nextLine();
		System.out.println("Enter title: ");
		String title=reader.nextLine();
		System.out.println("Enter author: ");
		String author=reader.nextLine();
		System.out.println("Enter TotalCopies:");
		int totalCopies=reader.nextInt();
	    Book book = new Book(bookId, title, author, totalCopies);
	    books.put(bookId, book);
	    System.out.println("Book added Successfully!");
	}
	public void registerMember() {
		Scanner reader= new Scanner(System.in);
	    System.out.println("Enter Member ID:");
	    String memberId = reader.nextLine();
	    if (members.containsKey(memberId)) {
	        System.out.println("Member ID already exists!");
	        return;
	    }
	    System.out.println("Enter Name:");
	    String name = reader.nextLine();
	    Member member = new Member(memberId, name);
	    members.put(memberId, member);
	    System.out.println("Member added successfully!");
	}
	public void borrowBook() {
		Scanner reader = new Scanner(System.in);
		System.out.println("Enter memberId:");
		String memberId=reader.nextLine();
	    if (!members.containsKey(memberId)) {
	        System.out.println("Member not found!");
	        return;
	    }
	    System.out.println("Enter BookId for Borrow:");
	    String bookId=reader.nextLine();
	    if(!books.containsKey(bookId)) {
	    	System.out.println("Book not Available");
	    	return;
	    }
	    Member member = members.get(memberId);
	    Book book = books.get(bookId);
	    if (member.getBorrowedBooks().size() >= 3) {
	        System.out.println("Borrow limit exceeded! Max 3 books allowed.");
	        return;
	    }

	    for (BorrowRecord record : member.getBorrowedBooks()) {
	        if (record.getBook().getBookId() == bookId && record.getReturnDate() == null) {
	            System.out.println("You already borrowed this book!");
	            return;
	        }
	    }
	    if (book.getAvailableCopies() <= 0) {
	        System.out.println("No copies available!");
	        return;
	    }
	    LocalDate borrowDate = LocalDate.now();
	    LocalDate dueDate = borrowDate.plusDays(14);

	    BorrowRecord record = new BorrowRecord(book, member, borrowDate, dueDate);

	    borrowRecords.add(record);
	    member.addBorrowRecord(record);
	    book.decreaseAvailableCopies();

	    System.out.println("Book borrowed successfully!");
	    System.out.println("Due Date: " + dueDate);
		
	}
	public void returnBook() {
		Scanner reader=new Scanner(System.in);
		System.out.println("Enter Member Id:");
		String memberId=reader.nextLine();
	    if (!members.containsKey(memberId)) {
	        System.out.println("Member not found!");
	        return;
	    }

	    System.out.println("Enter Book ID:");
	    String bookId=reader.nextLine();
	    if (!books.containsKey(bookId)) {
	        System.out.println("Book not found!");
	        return;
	    }
	    Member member = members.get(memberId);
	    Book book = books.get(bookId);

	    BorrowRecord activeRecord = null;
	    for (BorrowRecord record : member.getBorrowedBooks()) {
	        if (record.getBook().getBookId().equals(bookId) 
	                && record.getReturnDate() == null) {
	            activeRecord = record;
	            break;
	        }
	    }
	    if (activeRecord == null) {
	        System.out.println("This book was not borrowed by the member!");
	        return;
	    }
	    LocalDate returnDate = LocalDate.now();
	    activeRecord.setReturnDate(returnDate);

	    LocalDate dueDate = activeRecord.getDueDate();
	    long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);

	    long fine = 0;
	    if (overdueDays > 0) {
	        fine = overdueDays * 2;
	    }
	    book.increaseAvailableCopies();
	    member.removeBorrowRecord(activeRecord);

	    System.out.println("Book returned successfully!");

	    if (fine > 0) {
	        System.out.println("Overdue by " + overdueDays + " days.");
	        System.out.println("Fine to be paid: Rs " + fine);
	    } else {
	        System.out.println("No fine. Returned on time.");
	    }
	}
	public void searchBook() {

	    Scanner reader = new Scanner(System.in);

	    System.out.println("Enter bookId:");
	    String bookId = reader.nextLine();

	    if (!books.containsKey(bookId)) {
	        System.out.println("Book not found!");
	        return;
	    }

	    Book book = books.get(bookId);

	    System.out.println("Book Found:");
	    System.out.println("Title: " + book.getTitle());
	    System.out.println("Author: " + book.getAuthor());
	    System.out.println("Available Copies: " 
	            + book.getAvailableCopies() + "/" + book.getTotalCopies());
	}
	public void memberReport() {
		Scanner reader=new Scanner(System.in);
	    System.out.println("Enter Member ID:");
	    String memberId = reader.nextLine();

	    if (!members.containsKey(memberId)) {
	        System.out.println("Member not found!");
	        return;
	    }

	    Member member = members.get(memberId);
	    if (member.getBorrowedBooks().isEmpty()) {
	        System.out.println("No books currently borrowed.");
	        return;
	    }

	    System.out.println("Books borrowed by: " + member.getName());

	    boolean hasActive = false;

	    for (BorrowRecord record : member.getBorrowedBooks()) {

	        if (record.getReturnDate() == null) {

	            System.out.println("Book: " + record.getBook().getTitle());
	            System.out.println("Borrow Date: " + record.getBorrowDate());
	            System.out.println("Due Date: " + record.getDueDate());
	            hasActive = true;
	        }
	    }
	    if (!hasActive) {
	        System.out.println("No active borrowed books.");
	    }
	}
	public void bookReport() {
		Scanner reader=new Scanner(System.in);
	    System.out.println("Enter Book ID:");
	    String bookId =reader.nextLine();

	    if (!books.containsKey(bookId)) {
	        System.out.println("Book not found!");
	        return;
	    }

	    Book book = books.get(bookId);

	    System.out.println("Book Details:");
	    System.out.println("Title: " + book.getTitle());
	    System.out.println("Author: " + book.getAuthor());
	    System.out.println("Available Copies: " 
	            + book.getAvailableCopies() + "/" + book.getTotalCopies());
	    System.out.println("Currently Borrowed By:");

	    boolean isBorrowed = false;

	    for (BorrowRecord record : borrowRecords) {

	         if (record.getBook().getBookId().equals(bookId) 
	                && record.getReturnDate() == null) {

	            System.out.println("Member ID: " 
	                    + record.getMember().getMemberId());
	            System.out.println("Member Name: " 
	                    + record.getMember().getName());
	            System.out.println("Borrow Date: " 
	                    + record.getBorrowDate());

	            isBorrowed = true;
	        }
	    }

	    if (!isBorrowed) {
	        System.out.println("No active borrow records for this book.");
	    }
	}
	public void topBorrowers() {
	    if (members.isEmpty()) {
	        System.out.println("No members found.");
	        return;
	    }
	    List<Member> memberList = new ArrayList<>(members.values());
	    memberList.sort((m1, m2) ->Integer.compare(m2.getTotalBooksEverBorrowed(),m1.getTotalBooksEverBorrowed()));
	    System.out.println("Top Borrowers:");
	    int rank = 1;
	    for (Member m : memberList) {
	        System.out.println(rank + ". " + m.getName()
	                + " (ID: " + m.getMemberId() + ")"
	                + " - Total Borrowed: "
	                + m.getTotalBooksEverBorrowed());
	        rank++;
	    }
	    }
}
