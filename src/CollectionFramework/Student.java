package CollectionFramework;

public class Student implements Comparable<Student> {
	int sid;
	String name;
	double fees;
	String branch;
	int age;
	
	Student(int sid, String name, double fees, String branch, int age){
		this.sid =sid;
		this.name = name;
		this.fees = fees;
		this.branch = branch;
		this.age =age;
	}
	
	public String toString() {
		//return "studentId  : "+sid;
		//return " Fees : "+fees;
		//return " Age : "+age;
		return "[ Sid : "+sid+" Fees : "+fees+"Age : "+age+" Branch : "+branch+"  Name : "+name +" ]";
		
	}
	
	 public int compareTo(Student s) {
		// return s.sid-this.sid; // decending order based on sid
		
		 
		 
//		 if(this.fees == s.fees) { // decending order
//			 return 0;
//		 }
//		 else if(this.fees>s.fees) return -1;
//		 else return 1;
		 
//		 if(this.age == s.age) {
//			 return 0;
//		 }
//		 else if(this.age>s.age) return 1;
//		 else return -1;
//		 
		  return s.branch.compareTo(this.branch);
	 }
	
	
	

}
