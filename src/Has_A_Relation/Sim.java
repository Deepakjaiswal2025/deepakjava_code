package Has_A_Relation;

public class Sim {
	private double balance;
	private int phoneNo;
	public Sim(double balance, int phoneNo) {
		this.balance = balance;
		this.phoneNo = phoneNo;
	}
	public void  getBalace() {
		System.out.println(this.balance);
	}
	public void  getPhoneNo() {
		System.out.println(this.phoneNo);
	}
	public String toString() {
		return "balance :"+balance;
	}

}
