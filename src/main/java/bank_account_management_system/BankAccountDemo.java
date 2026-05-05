package bank_account_management_system;

import java.util.Scanner;


public class BankAccountDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Account holder name:");
		String name=sc.nextLine();
		
		System.out.println("Enter the Account holder AccountNumber:");
		String accountNumber=sc.nextLine();
		
		System.out.println("Enter intial balance:");
		double balance=sc.nextDouble();
		
		System.out.println("Enter the Account Type:");
		String accountType=sc.nextLine();
		
		// TODO Auto-generated method stub
		BankAccount bankAccount=new BankAccount(accountNumber, name, balance, accountType);
		
		bankAccount.displayAccountInfo();
		System.out.println("-------------------------------------------------");
		bankAccount.deposit(60000);
		System.out.println("-------------------------------------------------");
		bankAccount.withdraw(1234);
		System.out.println("-------------------------------------------------");
		bankAccount.displayAccountInfo();

	}

}