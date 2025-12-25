package Has_A_Relation;
import java.util.*;
public class Phone {
	private String model,color;
	private double price;
	private Sim sim;
	
	Scanner sc = new Scanner(System.in);
	
	public Phone( String color,String model, double price,double balance,int phoneNo){
		this.model = model;
		this.color = color;
		this.price = price;
		sim  = new Sim(balance, phoneNo);
	}
	
	public String toString() {
		return "[Model :"+model+" Color :"+color+" Price :"+price+" Sim :"+sim+"]";
	}
	
	/// for LAZY Instantiation --> to create helper method
   public void addExternalMemory() {
	   System.out.println("Do you want to add extra memory...?");
	   System.out.println("press y for yes no or n for no");
	   char ch = sc.next().charAt(0);
	   if(ch=='y') {
		   System.out.println("Brand :"+sc.next());
	   }else System.out.println("No need of External memory");
   }
	
	

}
