package generics;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Calendar;

public class CalenderClass {
	public static void main(String[] args) {
//		Calendar cal=Calendar.getInstance();
//		System.out.println(cal.DATE   +  "  "+ cal.DAY_OF_WEEK);
		
		System.out.println(LocalDate.now());
		System.out.println(LocalDate.MAX);
		System.out.println(LocalDate.EPOCH);
		System.out.println(LocalDate.MIN);
		System.out.println(LocalTime.MIDNIGHT);
		System.out.println(LocalTime.now());
		System.out.println(LocalTime.NOON);
		
		
	}
}
