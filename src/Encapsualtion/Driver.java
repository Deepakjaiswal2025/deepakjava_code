package Encapsualtion;

public class Driver {

	public static void main(String[] args) {
		Branch sbi = new Branch("deepak", 1023);
		System.out.println(sbi.getManager_name());
		System.out.println(sbi.getIfsc());
		//Branch ubi = new Branch();
		System.out.println(sbi);
	}

}
