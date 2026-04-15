package Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayLists {
	public static void main(String[] args)
	{
//		double[] sales= {23,76,-9,-8};
//		ArrayList<Double> l1=new ArrayList<>();
//		ArrayList<Double> l2=new ArrayList<>();
//		 for (double num : sales) {
//	            if (num > 0) {
//	                l1.add(num);
//	            } else if (num < 0) {
//	                l2.add(num);
//	            }
//	        }
//
//	        System.out.println("Positive values: " + l1);
//	        System.out.println("Negative values: " + l2);
		ArrayList<Integer> sales = new ArrayList<>(Arrays.asList(10,20,13,20,10,15));

        ArrayList<Integer> seen = new ArrayList<>();
        ArrayList<Integer> duplicates = new ArrayList<>();

        for (Integer num : sales) {
            if (seen.contains(num) && !duplicates.contains(num)) {
                duplicates.add(num);
            } else {
                seen.add(num);
            }
        }

        System.out.println( duplicates);
	}
}
