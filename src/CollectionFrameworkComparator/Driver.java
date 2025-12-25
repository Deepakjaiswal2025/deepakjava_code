package CollectionFrameworkComparator;

import java.util.Arrays;
import java.util.Scanner;

public class Driver {
	public static void main(String[] args) {
		
		Employee e1 = new Employee(100,"A",150);
		Employee e2 = new Employee(99,"B",100);
		Employee e3 = new Employee(101,"C",180);
		Employee e4 = new Employee(50,"T",120);
		Employee e5 = new Employee(80,"z",80);
		
		Employee[] arr = {e1, e2,e3,e4,e5};
		System.out.println("before sorting");
		for(Employee obj:arr) {
			System.out.println(obj);
		}
		Scanner sc = new Scanner(System.in);
		System.out.println("for sorting please give me number I want to sort Based On ooptin ");
		System.out.println("press 1, sorting for basedOnId");
		System.out.println("press 2, sorting for basedOnId");
		System.out.println("press 3, sorting for basedOnId");
		System.out.println("Enter your choice");
		int n = sc.nextInt();
		switch(n) {
		
		case 1:{
			Arrays.sort(arr, new BasedOnId());
			break;
		}
		case 2:{
			Arrays.sort(arr, new BasedOnName());
			break;
		}
		case 3:{
			Arrays.sort(arr, new BasedOnSalary());
			break;
		}
		default:
			System.out.println("Invalid option....!");
		}
		
		for(Employee obj : arr) {
			System.out.println(obj);
		}
		

	}

}
