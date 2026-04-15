package Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SetCollections {
	public static void main(String[] args)
	{
//		Set<Integer> set=new HashSet<>();
//		set.add(10);
//		set.add(20);
//		set.add(10);
//		set.add(60);
//		set.add(20);
//		for(Integer i:set)
//		{
//			System.out.println(i);
//		}
		ArrayList<Integer> arr=new ArrayList<>(Arrays.asList(10,20,30,10,40));
		Set<Integer> seen=new HashSet<>();
		Set<Integer> nonduplicates=new HashSet<>();
		for(Integer i:arr)
		{
			System.out.println(i);
		}
		for (int num : arr) {
		    if (!seen.add(num)) {
		        nonduplicates.remove(num);  
		    } else {
		        nonduplicates.add(num);   
		    }
		}

		System.out.println("Non-duplicate values are: " + nonduplicates);
	}
}
