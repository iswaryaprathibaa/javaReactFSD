package BankAssignment;
import java.util.*;

public class Driver {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Bank bank = new Bank(100); 
	       
	        int ch;
	        do {
	            System.out.println("1. Create account");
	            System.out.println("2. Deposit amount");
	            System.out.println("3. Withdraw amount");
	            System.out.println("4. Enquiry balance");
	            System.out.println("5. Transfer Amount");
	            System.out.println("6. Search Customer by account number");
	            System.out.println("7. Display all customers");
	            System.out.println("8. Exit");
	            System.out.print("Enter your choice: ");

	            ch = sc.nextInt();
	            switch (ch) {
	                case 1:
	                    sc.nextLine();
	                    System.out.print("Enter name: ");
	                    String name = sc.nextLine();

	                    System.out.print("Enter Balance: ");
	                    double balance = sc.nextDouble();
	                    sc.nextLine();

	                    System.out.print("Enter account type:");
	                    String accType = sc.nextLine();

	                    System.out.print("Enter email: ");
	                    String email = sc.nextLine();

	                    bank.createAccount( name, balance, accType, email);
	                    break;

	                case 2:
	                    System.out.print("Enter account number: ");
	                    int depAcc = sc.nextInt();

	                    System.out.print("Enter deposit amount: ");
	                    double depAmount = sc.nextDouble();

	                    bank.depositAmount(depAcc, depAmount);
	                    break;

	                case 3:
	                    System.out.print("Enter account number: ");
	                    int withAcc = sc.nextInt();

	                    System.out.print("Enter withdraw amount: ");
	                    double withAmount = sc.nextDouble();

	                    bank.withdrawAmount(withAcc, withAmount);
	                    break;

	                case 4:
	                    System.out.print("Enter account number: ");
	                    int balAcc = sc.nextInt();

	                    bank.enquiryBalance(balAcc);
	                    break;

	                case 5:
	                   
	                case 6:
	                    System.out.print("Enter Account Number to Search: ");
	                    int searchAcc = sc.nextInt();

	                    bank.searchCustomerByAccount(searchAcc);
	                    break;

	                case 7:
	                    bank.displayAllCustomers();
	                    break;

	                case 8:
	                    break;
	            }

	        } while (ch != 8);
	        sc.close();
	    }
}
