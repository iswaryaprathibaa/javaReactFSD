package Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MapCollections {
	public static void main(String[] args)
	{
		
//		  Map<String,Double>  map= new HashMap();	
//		  map.put("jan", 100.0);
//		  map.put("Feb", 300.0);
//		  map.put("March", 800.0);
//		  map.put("April", 900.0);
//		  map.put("Sep", 400.0);
//	 
//		  
//		  
//		  for(String i : map.keySet())
//		  {
//			  System.out.println("     " +     i +    "       "+    map.get(i));
//		  }
//        Scanner sc = new Scanner(System.in);
//        
//		 Map<Integer, String> map = new HashMap<>();
//	        map.put(101, "wjbdbwd");
//	        map.put(102, "bwjdbhb");
//	        map.put(103, "123dnj");
//	       
//	        int uid = sc.nextInt();
//	        String pwd = sc.next();
//
//	        if (map.containsKey(uid) && map.get(uid).equals(pwd)) {
//	            System.out.println("Valid");
//	        } else {
//	            System.out.println("Invalid...Try again");
//	        }
//	      
	       
	         
	                String[] fruits = {

	                    "Apple", "Banana", "Mango", "Apple", "Orange",

	                    "Banana", "Grapes", "Mango", "Apple", "Pineapple",

	                    "Orange", "Banana", "Apple", "Mango", "Grapes",

	                    "Banana", "Apple", "Orange", "Mango", "Banana"

	                };
	         
	              
	                Map<String,Integer> map=new HashMap<>();
	                for(String i:fruits)
	                {
	                	if(map.containsKey(i))
	                	{
	                		map.put(i, map.get(i)+1);
	                	}
	                	else {
	                		map.put(i, 1);
	                	}
	                }
	                for (Map.Entry<String, Integer> entry : map.entrySet()) {
	                    System.out.println(entry.getKey() + " : " + entry.getValue());
	                }
	                

	            }

	        
	         
			
			
		
	}

