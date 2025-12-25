package CollectionFramework;

import java.util.Arrays;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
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
		
		Arrays.sort(arr);
		System.out.println("after sorting");
		for(Employee obj:arr) {
			System.out.println(obj);
		}
		

	}
	

}
