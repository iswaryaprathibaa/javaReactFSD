package LibraryManagement;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	static ArrayList<Book> books = new ArrayList<>();
	static ArrayList<Member> members = new ArrayList<>();

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Welcome to Library Management System!");
		System.out.println("1. Create Member");
		System.out.println("2. Issue Book");
		System.out.println("3. Return Book");
		System.out.println("4. Add Book");
		System.out.println("5. Remove Book");
		System.out.println("6. Update Book");
		System.out.println("7. Show All Books");
		System.out.println("8. Remove Member");
		System.out.println("9. Exit");
		int ch=sc.nextInt();
		switch(ch)
		{
		case 1:
		{
			int id=sc.nextInt();
			sc.nextLine();
			if(memberCheck(id))
			{
				System.out.println("Member already exists!");
			}
			else {
			String name=sc.next();
			createMember(id,name);}
			break;
			
		}
		case 4:
		{
			
		}
		}
	}
	static void createMember(int id,String name)
	{
		Member m=new Member(id,name);
		members.add(m);
		System.out.println("Member added successfully!");
		return;
	}
	static boolean memberCheck(int id)
	{
		boolean flag=false;
		for(Member m:members)
		{
			if(m.memId==id)
				flag=true;
				else flag=false;
		}
		return flag;
	}
}
