package supercallstatement;

public class Driver {

	public static void main(String[] args) {
		C obj = new C(10,20,30,40);
	    System.out.println(obj.a);
	  System.out.println(obj.b);
	  System.out.println(obj.e);
	 System.out.println(obj.f);
	 
	 A obj1 = new C(10,20,30,40); // It's called UpCastintg
	 
		 System.out.println(obj1.a);
		  System.out.println(obj1.b);
			/* i can not access because obj1 only accss parent class members not a child class member. But if we want to
			 * access by referencing of parent class variable then you must use downCasting.
			 * System.out.println(obj1.e); 
			 * System.out.println(obj1.f);
			 */
		  
		  // Down casting
		  C obj2 = (C)obj1;
		  
		    System.out.println(obj2.a);
			  System.out.println(obj2.b);
			  System.out.println(obj2.e);
			 System.out.println(obj2.f);
			 
		A ob = new B(1,2,3,4);
		if(ob instanceof B) {
			B ob8 = (B)ob;
			System.out.println("DownCasting successful");
		}
		else System.out.println("can not down cast");
		
		  
	}

}
