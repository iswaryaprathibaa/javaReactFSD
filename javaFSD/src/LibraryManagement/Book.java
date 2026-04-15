package LibraryManagement;

public class Book {
	int bookId;
	String title;
	String author;
	boolean issuedStatus;
	public Book(int bookId, String title, String author) {
		super();
		this.bookId = bookId;
		this.title = title;
		this.author = author;
		this.issuedStatus=false;
	}
	@Override
	public String toString() {
		String status= issuedStatus ? "Issued" : "Available";
		return "Book [bookId=" + bookId + ", title=" + title + ", author=" + author + ", issuedStatus=" + status
				+ "]";
	}
	
}
