package Has_A_Relation;

public class Driver {

	public static void main(String[] args) {
		Phone p =  new Phone("Black","Nokia",1234,299,123456789);
		p.addExternalMemory();
		System.out.println(p);
		

	}

}
