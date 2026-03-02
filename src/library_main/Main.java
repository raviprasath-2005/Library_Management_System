package library_main;

import java.util.Scanner;

import service.LibraryService;
import java.util.*;
public class Main {
	    public static void main(String[] args) {
        	Scanner reader=new Scanner(System.in);
	        LibraryService libraryService = new LibraryService();
	        while(true) {
	        	System.out.println("Enter choice:\n"
	        			+ "1. Add Book\n"
	        			+ "2. Register Member\n"
	        			+ "3. Borrow Book\n"
	        			+ "4. Return Book\n"
	        			+ "5. Search Book\n"
	        			+ "6. Member Report\n"
	        			+ "7. Book Report\n"
	        			+ "8. Top Borrowers\n"
	        			+ "9. Exit\n");
	            int choice = Integer.parseInt(reader.nextLine());
	            switch(choice) {
	                case 1:
	                    libraryService.addBook();
	                    break;
	                case 2:
	                    libraryService.registerMember();
	                    break;
	                case 3:
	                    libraryService.borrowBook();
	                    break;
	                case 4:
	                    libraryService.returnBook();
	                    break;
	                case 5:
	                    libraryService.searchBook();
	                    break;
	                case 6:
	                    libraryService.memberReport();
	                    break;
	                case 7:
	                    libraryService.bookReport();
	                    break;
	                case 8:
	                    libraryService.topBorrowers();
	                    break;
	                case 9:
	                	System.exit(0);
	                	break;
	                default:
	                	System.out.println("Invalid choice");
	            }
	        }
	    }

}
