package Assignment_Java;

class BankAccount
{
	final String  ACCOUNT_TYPE ="Savings";
			int accountNumber;
			String accountHolderName;
			double balance;

	 BankAccount(int accountNumber, String accountHolderName, double balance) 
	 {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}
	 
	void displayAccountDetails()
	{
		System.out.println("Account Details");
		System.out.println("-----------------------------");
		System.out.println("Account Type : "+ACCOUNT_TYPE);
		System.out.println("Account Number : "+accountNumber);
		System.out.println("Account Holder Name : "+accountHolderName);
		System.out.println("Account Balance : "+balance);
	}
}

public class BankAccount_usingFinal {

	public static void main(String[] args) {
		
		BankAccount bank = new BankAccount(123456789,"Rohan Sharma",85000.00);
		bank.displayAccountDetails();
		
	}

}
