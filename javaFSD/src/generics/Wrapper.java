package generics;

import java.util.ArrayList;

public class Wrapper {
	public static void main(String[] args) {
//		int a=10;
//		Integer a1=Integer.valueOf(a);
//		System.out.println(a1);
//		int b=a1.intValue();
//		System.out.println(b);
		
		ArrayList<Integer> list = new ArrayList<>();

        int a = 50;
        Integer a1=Integer.valueOf(a);
        
        list.add(a1);         
        int b = a1.intValue()+40;
        System.out.println(a1);
        System.out.println(b);
	}
}
