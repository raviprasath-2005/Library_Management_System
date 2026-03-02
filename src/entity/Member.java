package entity;

import java.util.ArrayList;
import java.util.List;

public class Member {

    private String memberId;
    private String name;
    private List<BorrowRecord> borrowedBooks;
    private int totalBooksEverBorrowed;
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
        this.totalBooksEverBorrowed = 0;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public List<BorrowRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public int getTotalBooksEverBorrowed() {
        return totalBooksEverBorrowed;
    }
    public void addBorrowRecord(BorrowRecord record) {
        borrowedBooks.add(record);
        totalBooksEverBorrowed++;
    }

    public void removeBorrowRecord(BorrowRecord record) {
        borrowedBooks.remove(record);
    }
}