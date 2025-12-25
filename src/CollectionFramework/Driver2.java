package CollectionFramework;

import java.util.Arrays;

public class Driver2 {
   public static void main(String[] args) {
	 Student s1 = new Student(1,"golu",50000,"CSE",22);
	 Student s2 = new Student(3,"laudu",5000,"CSE",20);
	 Student s3 = new Student(4,"lalit",50300,"CSE",23);
	 Student s4 = new Student(6,"devansh",520000,"CSE",12);
	 Student s5 = new Student(12,"chandan",50800,"CSE",25);
	 Student s6 = new Student(5,"durgesh",54000,"CSE",24);
	 Student s7 = new Student(8,"chhutu",50600,"CSE",21);
	 Student[] arr = {s1,s2,s3,s4,s5,s6,s7};
	 System.out.println("before sorting");
	 for(Student obj:arr) {
		 System.out.println(obj);
	 }
	 
	 Arrays.sort(arr);
	 System.out.println("after sorting");
	 for(Student obj:arr) {
		 System.out.println(obj);
	 }
	 
	
	 
	 
   }
}
