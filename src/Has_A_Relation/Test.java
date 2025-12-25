package Has_A_Relation;
// car Has-A engine
class Engine{
	
	int hp;
	String egineno;
	public Engine(int hp, String egineno) {
		this.hp = hp;
	
		this.egineno = egineno;
	}
	public void start() {
		System.out.println(" engine is starting...");
		
	}
}
class Car {
	String color;
	String model;
	public void start() {
		System.out.println(" Car is starting...");
		
	}
	Car(String color, String model){
		this.color = color;
		this.model = model;

	}
}
public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
