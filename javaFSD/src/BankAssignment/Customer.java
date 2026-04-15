package BankAssignment;

public class Customer {
	private static int nextAccountNo = 1;
	private int account_no;
	private String name;
	private double balance;
	private String acc_type;
	private String email;
	
	
	public Customer(String name, double balance, String acc_type, String email) {
		this.account_no = nextAccountNo++;
		this.name = name;
		this.balance = balance;
		this.acc_type = acc_type;
		this.email = email;
	}
	public int getAccount_no() {
		return account_no;
	}
//	public void setAccount_no(int accoun_no) {
//		this.account_no = accoun_no;
//	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getAcc_type() {
		return acc_type;
	}
	public void setAcc_type(String acc_type) {
		this.acc_type = acc_type;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	 public void displayCustomer() {
	        System.out.println("Account Number : " + account_no);
	        System.out.println("Name   : " + name);
	        System.out.println("Balance   : " + balance);
	        System.out.println("Account Type : " + acc_type);
	        System.out.println("Email   : " + email);
	    }
	
}
