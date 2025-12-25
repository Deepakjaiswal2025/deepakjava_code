package Has_A_Relation;

public class External_Momory {
    private	String brand;
	private double price;
	private int capacity;
	
	public External_Momory(String brannd,double price,int capacity) {
		this.brand = brand;
		this.price = price;
		this.capacity = capacity; 
	}
	public String toString() {
		return "Brand : "+brand;
	}

}
