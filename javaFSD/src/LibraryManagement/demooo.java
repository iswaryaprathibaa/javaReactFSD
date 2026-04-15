package LibraryManagement;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;

public class demooo{

	static ArrayList<Book> books = new ArrayList<>();
	static ArrayList<Member> members = new ArrayList<>();

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice;

		do {
			System.out.println("1. Create Member");
			System.out.println("2. Issue Book");
			System.out.println("3. Return Book");
			System.out.println("4. Add Book");
			System.out.println("5. Remove Book");
			System.out.println("6. Update Book");
			System.out.println("7. Show All Books");
			System.out.println("8. Remove Member");
			System.out.println("9. Exit");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				createMember(sc);
				break;
			case 2:
				issueBook(sc);
				break;
			case 3:
				returnBook(sc);
				break;
			case 4:
				addBook(sc);
				break;
			case 5:
				removeBook(sc);
				break;
			case 6:
				updateBook(sc);
				break;
			case 7:
				showAllBooks();
				break;
			case 8:
				removeMember(sc);
				break;
			case 9:
				
				break;
		
			}
		} while (choice != 9);

		sc.close();
	}

	static void createMember(Scanner sc) {
		int id = sc.nextInt();
		sc.nextLine();

		if (findMember(id) != null) {
			System.out.println("Member ID already exists!");
			return;
		}

		String name = sc.nextLine();
		members.add(new Member(id, name));
		System.out.println("Member created successfully.");
	}

	static void addBook(Scanner sc) {
		System.out.print("Enter Book ID: ");
		int id = sc.nextInt();
		sc.nextLine();

		if (findBook(id) != null) {
			System.out.println("Book ID already exists!");
			return;
		}

		System.out.print("Enter Title: ");
		String title = sc.nextLine();

		System.out.print("Enter Author: ");
		String author = sc.nextLine();

		books.add(new Book(id, title, author));
		System.out.println("Book added successfully.");
	}

	static void issueBook(Scanner sc) {
		System.out.print("Enter Member ID: ");
		int memberId = sc.nextInt();

		System.out.print("Enter Book ID: ");
		int bookId = sc.nextInt();

		Member m = findMember(memberId);
		Book b = findBook(bookId);

		if (m == null) {
			System.out.println("Member not found!");
			return;
		}

		if (b == null) {
			System.out.println("Book not found!");
			return;
		}

		if (m.issuedBook != null) {
			System.out.println("Member already has a book issued!");
			return;
		}

		if (b.issuedStatus) {
			System.out.println("Book is already issued!");
			return;
		}

		m.issuedBook = b;
		m.issueDate = LocalDate.now();
		m.dueDate = m.issueDate.plusDays(7);
		b.issuedStatus = true;

		System.out.println("Book issued successfully.");
	}

	static void returnBook(Scanner sc) {
		System.out.print("Enter Member ID: ");
		int memberId = sc.nextInt();

		Member m = findMember(memberId);

		if (m == null) {
			System.out.println("Member not found!");
			return;
		}

		LocalDate returnDate = LocalDate.now();

		System.out.println("Return Date: " + returnDate);
		System.out.println("Due Date: " + m.dueDate);

		if (returnDate.isAfter(m.dueDate)) {
			long lateDays = ChronoUnit.DAYS.between(m.dueDate, returnDate);
			long fine = lateDays * 10;
			System.out.println("Late by " + lateDays + " days.");
			System.out.println("Fine = ₹" + fine);
		} else {
			System.out.println("Returned on time. No fine.");
		}

		m.issuedBook.issuedStatus= false;
		m.issuedBook = null;
		m.issueDate = null;
		m.dueDate = null;

		System.out.println("Book returned successfully.");
	}

	static void showAllBooks() {
		if (books.isEmpty()) {
			System.out.println("No books available.");
			return;
		}

		for (Book b : books) {
			System.out.println(b);
		}
	}

	static void removeBook(Scanner sc) {
		System.out.print("Enter Book ID to remove: ");
		int id = sc.nextInt();

		Book b = findBook(id);

		if (b == null) {
			System.out.println("Book not found!");
			return;
		}

		if (b.issuedStatus) {
			System.out.println("Cannot remove. Book is currently issued.");
			return;
		}

		books.remove(b);
		System.out.println("Book removed successfully.");
	}

	static void updateBook(Scanner sc) {
		System.out.print("Enter Book ID to update: ");
		int id = sc.nextInt();
		sc.nextLine();

		Book b = findBook(id);

		if (b == null) {
			System.out.println("Book not found!");
			return;
		}

		System.out.print("Enter New Title: ");
		b.title = sc.nextLine();

		System.out.print("Enter New Author: ");
		b.author = sc.nextLine();

		System.out.println("Book updated successfully.");
	}

	static void removeMember(Scanner sc) {
		System.out.print("Enter Member ID to remove: ");
		int id = sc.nextInt();

		Member m = findMember(id);

		if (m == null) {
			System.out.println("Member not found!");
			return;
		}

		if (m.issuedBook != null) {
			System.out.println("Cannot remove. Member has an issued book.");
			return;
		}

		members.remove(m);
		System.out.println("Member removed successfully.");
	}

	static Member findMember(int id) {
		for (Member m : members) {
			if (m.memId == id) {
				return m;
			}
		}
		return null;
	}

	static Book findBook(int id) {
		for (Book b : books) {
			if (b.bookId == id) {
				return b;
			}
		}
		return null;
	}
}