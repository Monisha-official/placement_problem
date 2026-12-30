package oops;
class bankaccount{
	private double balance;
	public void deposit(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("amount deposited");
		}
		else {
			System.out.println("Invalid");
		}
	}
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance=balance-amount;
			System.out.println("Amount successfully transmitted");
		}
		else {
			System.out.println("Insufficient balance");
		}
	}
	public double getbalance() {
		return balance;
	}
}
public class encapsulation {
	
	public static void main(String[] args) {
		bankaccount b=new bankaccount();
		b.deposit(5000);
		b.withdraw(3000);
		System.out.println("Current balance: "+b.getbalance());;
	}

}
