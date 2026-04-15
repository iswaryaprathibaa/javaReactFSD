package CustomException;

import java.util.*;

@SuppressWarnings("serial")
class InvalidAgeException extends Exception {
	public InvalidAgeException(String message) {
        super(message);
    }
}


class sample{
	@SuppressWarnings("resource")
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		try {
		int age=sc.nextInt();
		
		if(age<0 || age>100)
		{
			throw new InvalidAgeException("Invalid Age.........try again");
		}
		}
		catch(InvalidAgeException e)
		{
			System.out.println(e.getMessage());
		}
		sc.close();
	}
}
