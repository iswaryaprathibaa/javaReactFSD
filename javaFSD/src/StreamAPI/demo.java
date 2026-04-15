package StreamAPI;

import java.util.Arrays;
import java.util.List;
 
public class demo {
 
	public static void main(String[] args) {
		
		
	  List <Integer> marks= Arrays.asList(10,40,60,70);
	  marks.stream().filter(i->i<30).map(i->i+5).forEach(System.out::print);
	  
//	  for(Integer i : marks)
//	  {
//			System.out.println(i);
// 
//		  
//	  }
//	  marks.stream().forEach(i->System.out.println(i));
//	  marks.stream().filter(i->i>50).forEach(i->System.out.println(i));
//	  long c=marks.stream().filter(i->i>50).count();
//	  System.out.println(c);
//	  marks.stream().sorted().forEach(i->System.out.println(i));
//	  List<String> users=Arrays.asList("kavita","jatin","ajay","ram","arti");
//	  users.stream().sorted().forEach(i->System.out.println(i));
//	  users.stream().filter(i->i.startsWith("a")).forEach(i->System.out.println(i));
	  
	}
}
		