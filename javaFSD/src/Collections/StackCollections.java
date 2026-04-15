package Collections;

import java.util.Stack;

public class StackCollections {
	public static void main(String[] args)
	{
		String str="34+7*";
		Stack<Integer> st = new Stack<>();

		for (char ch : str.toCharArray()) {
		    if (Character.isDigit(ch)) {
		        st.push(ch - '0');
		    } else {
		        int b = st.pop();
		        int a = st.pop();

		        if (ch == '+') {
		            st.push(a + b);
		        } else if (ch == '-') {
		            st.push(a - b);
		        } else if (ch == '*') {
		            st.push(a * b);
		        } else if (ch == '/') {
		            st.push(a / b);
		        }
		    }
		}

		System.out.println("Result: " + st.pop());
	}
}
