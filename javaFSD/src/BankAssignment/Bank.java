package BankAssignment;

public class Bank {
	Customer[] customers;
	int count;
	    public Bank(int size) {
	        customers = new Customer[size];
	        count = 0;
	    }

	  
	    public int searchCustomer(int accountNumber) {
	        for (int i = 0; i < count; i++) {
	            if (customers[i].getAccount_no() == accountNumber) {
	                return i;
	            }
	        }
	        return -1;
	    }

	    public void createAccount(String name, double balance, String accountType, String email) {
	    
	        customers[count] = new Customer( name, balance, accountType, email);
	        count++;

	        System.out.println("Account created successfully!");
	    }


	    public void depositAmount(int accountNumber, double amount) {
	        int exists= searchCustomer(accountNumber);

	        if (exists == -1) {
	            System.out.println("Customer not found!");
	            return;
	        }
	        if (amount <= 0) {
	            System.out.println("Invalid deposit amount!");
	            return;
	        }
	        double newBalance = customers[exists].getBalance() + amount;
	        customers[exists].setBalance(newBalance);

	        System.out.println("Amount deposited");
	    }

	    public void withdrawAmount(int accountNumber, double amount) {
	        int exists = searchCustomer(accountNumber);

	        if (exists== -1) {
	            System.out.println("Customer not found!");
	            return;
	        }
	        if (amount <= 0) {
	            System.out.println("Invalid withdrawal amount!");
	            return;
	        }
	        if (amount > customers[exists].getBalance()) {
	            System.out.println("Insufficient balance!");
	            return;
	        }

	        double newBalance = customers[exists].getBalance() - amount;
	        customers[exists].setBalance(newBalance);

	        System.out.println("Amount withdrawn");
	    }

	    public void enquiryBalance(int accountNumber) {
	        int exists = searchCustomer(accountNumber);

	        if (exists == -1) {
	            System.out.println("Customer not found!");
	            return;
	        }

	        System.out.println("Name   : " + customers[exists].getName());
	        System.out.println("Balance : " + customers[exists].getBalance());
	    }


	    public void searchCustomerByAccount(int accountNumber) {
	        int exists = searchCustomer(accountNumber);

	        if (exists == -1) {
	            System.out.println("Customer not found!");
	        } else {
	            System.out.println("Customer found!");
	            customers[exists].displayCustomer();
	        }
	    }

	  
	    public void displayAllCustomers() {
	        if (count == 0) {
	            System.out.println("No customers available!");
	            return;
	        }

	        for (int i = 0; i < count; i++) {
	            customers[i].displayCustomer();
	        }
	    }
	}

