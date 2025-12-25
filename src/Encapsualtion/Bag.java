package Encapsualtion;

public class Bag {
	private String color;
	private double price;
	
	public Bag(String color, double price) {
		this.color = color;
		if(price<0) {
			System.out.println("Invalid price...");
		}
		else this.price = price;
	}
	

	public String getColor() {
		return color;
	}


	public void setColor(String color) {
		this.color = color;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	
}
