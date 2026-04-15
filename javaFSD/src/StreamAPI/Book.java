package StreamAPI;

class Book{
	   private int id;
	   private String title;
	   private String author;
	   private double price;
	   private String category;
	  
	   
	   
	   public int getId() {
		return id;
	}
	   public String getTitle() {
		   return title;
	   }
	   public String getAuthor() {
		   return author;
	   }
	   public double getPrice() {
		   return price;
	   }
	   public String getCategory() {
		   return category;
	   }
	  
	   public Book(int id, String title, String author, double price, String category) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.price = price;
		this.category = category;
	   }
	   @Override
	   public String toString() {
		return "Book [id=" + id + ", title=" + title + ", author=" + author + ", price=" + price + ", category="
				+ category + "]";
	   }
	   
	   
}