package CollectionFramework;

import java.util.Objects;
import java.util.Arrays;
public class Book1 implements Comparable {
	double price;
	String bookname;
	Book1(double price){
		this.price = price;
	}
	
	public static void main(String[] args) {
//	  Book1 b1 = new Book1(100);
//	  Book1 b2 = new Book1(100);
//	  System.out.println(b1==b2);
//	  System.out.println(b1.equals(b2));
//	  System.out.println(b1.compareTo(b2));
		  Book1 b1 = new Book1(100);
		  Book1 b2 = new Book1(10);
		  Book1 b3 = new Book1(120);
		  Book1 b4 = new Book1(30);
		  Book1 b5 = new Book1(500);
		  Book1 b6 = new Book1(234);
		  Book1[] arr = {b1,b2,b3,b4,b5,b6};
		  System.out.println("before sorting");
		  for(Book1 obje: arr) {
			  System.out.println(obje+" ");
		  }
		  System.out.println();
		  Arrays.sort(arr);
		  System.out.println("after sorting");
		  for(Book1 obje: arr) {
			  System.out.println(obje+" ");
		  }
	}
	@Override
	public int hashCode() {
		return Objects.hash(price);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Book1 other = (Book1) obj;
		return Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price);
	}
	
	public int compareTo(Object o) {
		Book1 b = (Book1) o; // Upcasting because I passed Object type data type in the CompareTo();
		if(this.price == b.price) {
			return 0;
		}
		else if(this.price>b.price)
			return 1;
		else return -1;
	}
	
	public String toString() {
		return " price : "+price;
	}
	
	

}
