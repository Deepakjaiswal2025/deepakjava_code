package ObjectClass;

import java.util.Objects;

public class Book {
	String title;
	String author;
	double price;

	Book(String title, String author, double price) {
		this.title = title;
		this.author = author;
		this.price = price;
	}

	public static void main(String[] args) {
		Book b1 = new Book("History", "vaibhav", 2000);
		Book b2 = new Book("History", "vaibhav", 2000);
		System.out.println(b1);
		System.out.println(b2);
		System.out.println(b1==b2);
		System.out.println(b1.equals(b2));
		System.out.println(b1.hashCode());
		System.out.println(b2.hashCode());
		System.out.println(b1.hashCode()==b2.hashCode());
	}

	 public String toString() {
	   return"[Title : "+title+"Author : "+author+"Price :"+price+ "]"; 
	 }
	 
	public boolean equals(Book b) {
			return this.author== b.author && this.title==b.title &&this.price == b.price;
			
		}
	
	public int hashCode() {
		return Objects.hash(title, author, price);
	}



}
