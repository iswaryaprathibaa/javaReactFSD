package Interface;

public class Driver {
	public static void main(String[] args) {
			
			Calculator sum=(a,b)-> a+b;
			
			System.out.println(sum.operation(12,78));
	 
			
			
		Calculator sub=(a,b)-> a-b;
			
			System.out.println(sub.operation(12,78));
			
		}
 
}
