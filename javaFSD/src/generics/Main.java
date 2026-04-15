

package generics;

public class Main {
	public static void main(String[] args)
	{
		Demo<Integer> d=new Demo<>();
		d.setValue(20);
		System.out.println(d.getValue());
		
		Demo<String> s=new Demo<>();
		s.setValue("hello");
		System.out.println(s.getValue());
	}
}
