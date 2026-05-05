package bank_account_management_system;

public class BankAccount{
	private String accountNumber;
	private String accountHolderName;
	private double balance;
	private String accountType;
	public BankAccount(String accountNumber, String accountHolderName,double balance, String accountType) {
		if(accountHolderName==null || accountHolderName.isEmpty()) {
			System.out.println("Account holder name can't be empty.");
			return;
		}
		else if(balance<1000) {
			System.out.println("Balance must be atleast 1000.");
			return;
		}
		else if(!accountType.equalsIgnoreCase("savings") && !accountType.equalsIgnoreCase("current")) {
			System.out.println("Select correct account type.");
			return;
		}
		
		
		
	   this.accountNumber=accountNumber;
	   this.accountHolderName=accountHolderName;
	   this.balance=balance;
	   this.accountType=accountType;
	}
	
	
	
	public void setAccountHolderName(String accountHolderName) {
		if(accountHolderName==null || accountHolderName.isEmpty()) {
			System.out.println("Account holder name can't be empty.");
			return;
		}
		this.accountHolderName = accountHolderName;
	}
	
	
	public void setAccountType(String accountType) {
		 if(accountType.toLowerCase()!="savings" && accountType.toLowerCase()!="current") {
				System.out.println("Select correct account type.");
				return;
			}
		this.accountType = accountType;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public String getAccountHolderName() {
		return accountHolderName;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public String getAccountType() {
		return accountType;
	}
	
	// Business Methods
	
	public boolean deposit(double amount) {
		System.out.println("Depositing ₹"+amount+"...");
		if(amount>0 && amount<=50000) {
			balance+=amount;
			System.out.println("Deposit successful! New Balance: ₹"+balance);
			return true;
		}
		else if(amount>50000) {
			System.out.println("Deposit failed! Maximum deposit per transaction is ₹50,000.");
		}
		else {
			System.out.println("Deposit failed.");	
		}
		return false;
	}
	
	public boolean withdraw(double amount) {
		System.out.println("Withdrawing ₹"+amount+"...");
		if(amount>0 && balance-amount>=1000) {
			balance-=amount;
			System.out.println("Withdrawl successful! New Balance: ₹"+balance);
			return true;
		}
		else if(balance-amount<=1000) {
			System.out.println("Insufficient balance! Minimum ₹1000 must be maintained.");
		}
		else {
			System.out.println("Withdrawl failed.");
		}
		return false;
	}
	
	public void displayAccountInfo() {
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Account Holder Name: "+accountHolderName);
		System.out.println("Balance: ₹"+balance);
		System.out.println("Account Typer: "+accountType);

	}
	
}

