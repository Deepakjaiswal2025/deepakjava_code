package Encapsualtion;

public class Branch {
	private String manager_name;
	private int ifsc;

	
	  public Branch(String manager_name, int ifsc) {
	  
	   this.manager_name = manager_name;
	   if(ifsc<9999 && ifsc<100000) {
	   System.out.println("Invalid ifsc code"); 
	   } 
	    else this.ifsc = ifsc; 
	  
	  }
	 
	 
	public String getManager_name() {
		return manager_name;
	}

	public void setManager_name(String manager_name) {
		this.manager_name = manager_name;
	}

	public int getIfsc() {
		return ifsc;
	}

	public void setIfsc(int ifsc) {
		if (ifsc > 9999) {
			this.ifsc = ifsc;

		} else
			System.out.println("Invalid ifsc code");
	}
	public String toString() {
		return this.manager_name+this.ifsc;
	}

	public static void main(String[] args) {

	}

}
