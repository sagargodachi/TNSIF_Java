package org.tnsif.cg.c2tc.oops;

class BankAccount
{
	double balance = 100000;
	void deposit(double amount) {
		if(amount>0) {
			balance= balance+ amount;
			System.out.println("Amount Deposit:"+ amount);
			System.out.println("Balance:"+balance);
			
		}
		else {
			System.out.println("Invalid deposit Amount:");
		}
	}
	void withdraw(double amount) {
		if(amount>0 && amount<=2000) {
			balance = balance - amount;
			
			System.out.println("Amount Widthwral:"+ amount);
			System.out.println("Balance after withdraw:"+ balance);
		}
	}
}

class savingsAccount extends BankAccount  //child class
{
	void calculateIntrest() {
		double rate = 5.0;
		double intrest = balance * rate /100;
	
		balance = balance + intrest;
		
		System.out.println("Intrest:"+ intrest);
		System.out.println("Total Balance:"+balance);
	}
}

public class SingalLevelInheritanceDemo {
	public static void main(String[] args) {
		savingsAccount obj = new savingsAccount();
		
		obj.deposit(3000);
		obj.withdraw(2000);
		obj.calculateIntrest();
		
	}

}
