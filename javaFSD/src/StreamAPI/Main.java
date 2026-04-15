package StreamAPI;


import java.util.*;

public class Main {
	public static void main(String[] args)
	{
		List<Employee> emp=new ArrayList<>();
		Employee e1=new Employee(101,"ajay",5000.00);
		Employee e2=new Employee(102,"sanjay",55000.00);
		Employee e3=new Employee(103,"aju",54000.00);
		Employee e4=new Employee(104,"akash",500.00);
		Employee e5=new Employee(105,"ajee",89000.00);
		emp.add(e1);
		emp.add(e2);
		emp.add(e3);
		emp.add(e4);
		emp.add(e5);
//		for(Employee e: emp)
//		{
//			System.out.println(e.toString());
//		}
//		emp.stream().forEach(System.out::println);
		emp.stream().filter(i->i.getSalary()>20000).forEach(System.out::println);
	}
}
