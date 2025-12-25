package Anntations;

// method override concept
class DB_Driver{ // super class
	public void getDriver() {
		System.out.println("Type-1 Driver");
	}
}

class New_DB_Driver extends DB_Driver{ // sub class
	
	// in case you make spelling mistake of method name 
	// there is no method overriding
	// use annotation  
	@Override
	public void getDriver() {
		System.out.println("Type-4 Driver");
	}
	
}
public class Test {

	public static void main(String[] args) {
		DB_Driver driver = new New_DB_Driver();
		driver.getDriver();

	}

}

