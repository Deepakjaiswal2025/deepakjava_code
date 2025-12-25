package Anntations;

import java.util.ArrayList;

class Bank{
	@SuppressWarnings("unchecked")
	public ArrayList get_Customer_Details() {
		ArrayList al = new ArrayList();
		al.add("AAA");
		al.add("BBB");
		al.add("CCC");
		al.add("DDD");
		return al;
		
	}
}
public class SuppresswarnissAnnotations {

	public static void main(String[] args) {
		Bank bank = new Bank();
		ArrayList list = bank.get_Customer_Details();
		System.out.println(list);
		//[AAA, BBB, CCC, DDD]

	}

}
