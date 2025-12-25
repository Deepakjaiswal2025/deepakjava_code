package ExceptionHandling;
import java.util.Scanner;
public class MultipleCatchBlocks {

	public static void main(String[] args) {
		System.out.println("program is started......");
		Scanner sc = new Scanner(System.in);
		String s = null;
		System.out.println("enter the number........");
		int num = sc.nextInt();
		
		try {
			//System.out.println(s.length());
			System.out.println(100/num);
		}
/*		catch(ArithmeticException e) {
			System.out.println("handled exception......");
			System.out.println(e.getMessage());
			System.out.println("by zero......."+ e);
		} catch(NullPointerException e) {
			System.out.println("handled exception......");
			System.out.println(e.getMessage());
			System.out.println(e);
		}catch(NumberFormatException e) {
			System.out.println("handled exception......");
			System.out.println(e.getMessage());
			System.out.println(e);
		}*/
		
		// One single catch block can be handle instead of all catch block
		catch(Exception e) { // super class
			System.out.println("handled exception......");
			System.out.println(e.getMessage());
		//	System.out.println(e);
		}
		System.out.println("Program finshed..........");
	}

}
