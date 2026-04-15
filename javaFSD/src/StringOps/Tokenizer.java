package StringOps;

import java.util.StringTokenizer;

public class Tokenizer {
	public static void main(String[] args) {
//		  StringTokenizer st = new StringTokenizer("we,will,play,sports",",");
//	      
//	      while(st.hasMoreElements())
//	      {
//	    	  System.out.println(st.nextToken());
//	      }
		        String str = "we will play sports";

		        String[] list = str.split(" ");

		        for (String s : list) {
		            int vowel = 0;

		            for (int i = 0; i < s.length(); i++) {
		                char ch = Character.toLowerCase(s.charAt(i));

		                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
		                    vowel++;
		                }
		            }

		            System.out.println("Word: " + s);
		            System.out.println("Length: " + s.length());
		            System.out.println("Vowels: " + vowel);
		        }
		    }
		
	}

