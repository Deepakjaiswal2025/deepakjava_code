package ExceptionHandling;
import java.util.Scanner;
public class AgeValidator {

	public static void main(String[] args)  throws Exception { 
		System.out.println("Program is start.............");
		
		Scanner sc = new Scanner(System.in);
	    System.out.println("Enter the age......");
	    int age = sc.nextInt();
	    checkAge(age);
	    System.out.println("Program is completed....");

	}
	public static void checkAge(int age) throws Exception {
		if(age < 18) {
			throw new Exception("you are under 18, not eligible voting for vote");
		}
		System.out.println("You are eligible......");
	}

}
