package org.tnsif.cg.c2tc.oops;

public class ObjectDemo_FoodItem {
	// variable
	
	String name;
	double price;
	String category;
	
	void displayDetails() {
		
		System.out.println("FoodName: "+ name );
		System.out.println("Food Price:" + price);
		System.out.println("Category: "+ category);
		
	}	
	public static void main(String[] args) {
		
		ObjectDemo_FoodItem item1=new ObjectDemo_FoodItem ();
		item1.name="Beg Burger";
		item1.price=129.44;
		item1.category="Fast Food";
		
		ObjectDemo_FoodItem item2=new ObjectDemo_FoodItem ();
		item2.name="Panner Pizza";
		item2.price=229.44;
		item2.category="Itlian";
		
		ObjectDemo_FoodItem item3=new ObjectDemo_FoodItem ();
		item3.name="Cold Coffee";
		item3.price=129.44;
		item3.category="Beverage";
		
		ObjectDemo_FoodItem item4 = new ObjectDemo_FoodItem();
		
		item4.name="PannerBriyani";
		item4.price=450;
		item4.category="Dinner";
		
		
		item1.displayDetails();
		item2.displayDetails();
		item3.displayDetails();	
		item4.displayDetails();
		
	}
		
		
}
	




	
	
