package StreamAPI;


import java.util.*;
import java.util.stream.Collectors;

public class BookMain {
	public static void main(String[] args)
	{
		@SuppressWarnings("unused")
		List<Book> books = Arrays.asList(
				   new Book(1, "Java Basics", "James", 500, "Programming"),
				   new Book(2, "Spring Boot", "Rod", 800, "Programming"),
				   new Book(3, "Python Guide", "Guido", 600, "Programming"),
				   new Book(4, "History India", "Ram", 300, "History"),
				   new Book(5, "Maths 101", "Shyam", 200, "Education"),
				   new Book(6, "Data Structures", "Mark", 700, "Programming"),
				   new Book(7, "English Grammar", "John", 250, "Education"),
				   new Book(8, "AI Basics", "Andrew", 900, "Technology"),
				   new Book(9, "Machine Learning", "Andrew", 1200, "Technology"),
				   new Book(10, "World War", "Alex", 400, "History")
				);
		books.stream().map(b->b.getTitle()).forEach(System.out::println);
		books.stream().filter(b->b.getPrice()>500).forEach(System.out::println);
		long c=books.stream().count();
		System.out.println(c);
		Optional<Book> maxBook = books.stream().max((b1, b2) -> Double.compare(b1.getPrice(), b2.getPrice()));
		maxBook.ifPresent(b -> System.out.println(b));
		Optional<Book> minBook = books.stream().min((b1, b2) -> Double.compare(b1.getPrice(), b2.getPrice()));
		minBook.ifPresent(b -> System.out.println(b));
		books.stream().map(b -> b.getAuthor()).distinct().forEach(a -> System.out.println(a));
		books.stream().sorted((b1,b2)->Double.compare(b1.getPrice(), b2.getPrice())).forEach(System.out::println);
		books.stream().sorted((b1,b2)-> b2.getTitle().compareTo(b1.getTitle())).forEach(System.out::println);
		books.stream().filter(b->b.getCategory().equals("Programming")).forEach(System.out::println);
		OptionalDouble avg = books.stream().mapToDouble(b -> b.getPrice()).average();
		System.out.println(avg.getAsDouble());
		Map<String, List<Book>> grouped = books.stream().collect(Collectors.groupingBy(b -> b.getCategory()));
		grouped.forEach((k, v) -> {
		System.out.println(k + " -> " + v);
			});
	}
}
