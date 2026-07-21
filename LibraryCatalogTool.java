package librarycatalogtool;
import java.util.Scanner;
class Book {
	    int bookId;
	    String title;
	    String author;

	    void getDetails(Scanner sc) {
	        System.out.print("Enter Book ID: ");
	        bookId = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Book Title: ");
	        title = sc.nextLine();

	        System.out.print("Enter Author Name: ");
	        author = sc.nextLine();
	    }

	    void displayDetails() {
	        System.out.println("\nBook ID     : " + bookId);
	        System.out.println("Book Title  : " + title);
	        System.out.println("Author      : " + author);
	    }
	}

	public class LibraryCatalogTool {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of books: ");
	        int n = sc.nextInt();

	        Book[] books = new Book[n];

	        // Input book details
	        for (int i = 0; i < n; i++) {
	            System.out.println("\nEnter Details of Book " + (i + 1));
	            books[i] = new Book();
	            books[i].getDetails(sc);
	        }

	        // Display all books
	        System.out.println("\n===== LIBRARY CATALOG =====");
	        for (int i = 0; i < n; i++) {
	            books[i].displayDetails();
	        }

	        // Search by Book ID
	        System.out.print("\nEnter Book ID to Search: ");
	        int searchId = sc.nextInt();

	        boolean found = false;

	        for (int i = 0; i < n; i++) {
	            if (books[i].bookId == searchId) {
	                System.out.println("\nBook Found!");
	                books[i].displayDetails();
	                found = true;
	                break;
	            }
	        }

	        if (!found) {
	            System.out.println("Book not found.");
	        }

	        sc.close();
	    }
	}



