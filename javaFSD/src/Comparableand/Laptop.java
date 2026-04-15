package Comparableand;

public class Laptop implements Comparable{
	int price;
	String brand;
	public Laptop(int price, String brand) {
		super();
		this.price = price;
		this.brand = brand;
	}
	public int compareTo(Object o)
	{
		Laptop l=(Laptop)o;
		
		return this.price-l.price;
	}
	@Override
	public String toString() {
		return "Laptop [price=" + price + ", brand=" + brand + "]";
	}
	
	
}
