package ExceptionHandling;

import java.util.Scanner;

public class ExceptionDemo {

	public static void main(String[] args) {
		System.out.println("program is started.....");
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a number");
//		int num = sc.nextInt();
//		
//	    System.out.println(100/num);
		
		/*
		 * String s = null;
		 System.out.println(s.length()); // " java.lang.NullPointerException
		*/
		String s1 = ""; // length of string is 0
		String s2 = "Deepak"; // 6
		System.out.println(s1.length());
		System.out.println(s2.length());
        System.out.println("Program is completed");
        System.out.println("Program is exited.....");
	}

}
