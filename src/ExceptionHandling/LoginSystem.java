package ExceptionHandling;

import java.io.IOException;
import java.util.Scanner;

public class LoginSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	    System.out.println("take input from User...");
		String username = sc.nextLine();
		String password = sc.nextLine();
		try {
			validateLogin(username, password);

		}
		 catch (Exception e) {
			System.out.println("Login falied!..."+ e.getMessage());
		}
		
		System.out.println("Program end.....");

	}
	
	public static void validateLogin(String username, String password) throws Exception{
		if(!username.equals("Admin")) {
			throw new Exception("Invalid username........");
		}
		if(!password.equals("3210")) {
			throw new Exception ("wrong password... try agian!");
		}
		System.out.println("Login succefull .....");
		
	}

}
