package org.tnsif.c2tc.javabasics;

// Food Delivery
public class DataTypeDemo {

	public static void main(String[] args) {
		
		int orderId = 101;
		double price = 299.99;
		boolean isDelivery = false;
		char rating = 'A';
		float Deliverydistances = 5.3f;
		long DeliveryboyMobile = 9848567895L;
		byte DelivereyTime=45;
		short ResturantId = 12;
		
		// non Primitive Data type
		
		String CustomerName = "Prashanth";
		String[] foodItems = {"Burger", "Fries","Coke"};	
		
		System.out.println("Order Summary ");
		System.out.println("Customer Name :" + CustomerName);
		System.out.println("OrderId :"+ orderId);
		System.out.println("ResturantId :"+ ResturantId);
		System.out.println("Deliveryboy Contact :" +DeliveryboyMobile);
		System.out.println("Food Items:");
		for(String item:foodItems) {
			System.out.println(" -" + item);
			
		}
		
		System.out.println("Total price"+ price);
		System.out.println("Delivery Distance"+Deliverydistances);
		System.out.println("Expected Time:" + DelivereyTime);
		System.out.println("is Delivery: "+ isDelivery);
		System.out.println("Rating: "+rating);
		// TODO Auto-generated method stub

	}

}
