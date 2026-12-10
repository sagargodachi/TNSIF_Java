package org.tnsif.cg.c2tc.oops;

abstract class ATM
{
	void welcomeMessage()// Concrete Method
	{
		System.out.println("Welcome to ATM : ");
	}
	
	abstract void insertCard(); //abstract
	abstract void enterPin();
	abstract void withDraw();
	abstract void checkBalance();
}


class SBI extends ATM
{
	


	@Override
	void insertCard() {
		System.out.println("Card inserted successfully");
		
	}

	@Override
	void enterPin() {
		System.out.println("Pin entered sucessfully");
		
	}

	@Override
	void withDraw() {
		System.out.println("Enter the amount to withdraw");
		System.out.println("Please collect the cash");
		
	}

	@Override
	void checkBalance() {
		System.out.println("Your balance is displayed");
		
	}
}

public class AbstractionDemo {

	public static void main(String[] args) {
		
		SBI sbi = new SBI();
		sbi.insertCard();
		sbi.enterPin();
		sbi.withDraw();
		sbi.checkBalance();
		
		// TODO Auto-generated method stub

	}
}



