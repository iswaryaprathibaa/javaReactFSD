package Comparableand;

import java.util.Arrays;

public class main  {
		public static void main(String[] args) {
			Laptop[] l= {
					new Laptop(255000,"hp"),
					new Laptop(27000,"acer"),
					new Laptop(105000,"m1"),
					
			};
			Arrays.sort(l);
			for(int i=0;i<l.length;i++)
			{
				System.out.println(l[i]);
			}
		}
}
