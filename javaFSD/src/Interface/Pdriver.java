package Interface;

public class Pdriver {
	public static void main(String[] args) {
		
		Phone airtel=(int r)->System.out.println("Airtel "+r +"Rs");
		airtel.calling(2);
		Phone vodafone=(int r)->System.out.println("Vodafone "+r +"Rs");
		vodafone.calling(10);
		Phone jio=(int r)->System.out.println("Jio "+r +"Rs");
		jio.calling(12);
		airtel.msg();
		vodafone.msg();
		jio.msg();
	
	}
}
