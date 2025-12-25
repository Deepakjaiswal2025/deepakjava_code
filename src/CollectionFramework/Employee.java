package CollectionFramework;

public class Employee implements Comparable<Employee> {
      int id;
      String name;
      double salary;
      
      Employee(int id, String name, double salary){
    	  this.id = id;
    	  this.name = name;
    	  this.salary = salary;
      }
      public String toString() {
  		return " Name : "+name+" Id :"+id; 
  	}
      
      public int compareTo(Employee o) { 
    	  return o.id-this.id;
    	  
      }
      
}
