package pattern;

public class Traingle {     
// 1).	
//	* 
//	* * 
//	* * * 
//	* * * * 

//	// 2).
//	* * * * 
//	* * * 
//	* * 
//	* 


	public static void main(String[] args) {
//		* 
//		* * 
//		* * * 
//		* * * * 
		/* 1).
		 * for(int i=1;i<=4;i++) { for(int j=1;j<=i;j++) { System.out.print("*"+" "); }
		 * System.out.println(); }
		 */
		
		/* 	// 2).
//	* * * * 
//	* * * 
//	* * 
//	* 
		 * for(int i=4;i>=1;i--) { for(int j=1;j<=i;j++) { System.out.print("*"+" "); }
		 * System.out.println(); }
		 */
		
		// 3).
//		* 
//		* * 
//		* * * 
//		* * * * 
//		* * * * 
//		* * * 
//		* * 
//		* 

		/*
		 * for(int i=1;i<=4;i++) { for(int j=1;j<=i;j++) { System.out.print("*"+" "); }
		 * System.out.println(); } for(int i=4;i>=1;i--) { for(int j=1;j<=i;j++) {
		 * System.out.print("*"+" "); } System.out.println(); }
		 */
		
		//4)
//	        * 
//	      * * 
//	    * * * 
//	  * * * * 

		/*
		 * for(int i= 1;i<=4;i++) { for(int j =3;j>=i;j--) { System.out.print("  "); //
		 * press 2 space button }
		 * 
		 * for(int k=1;k<=i;k++) { System.out.print("*"+" "); } System.out.println(); }
		 */
	
		
		// 5).
//		* * * * 
//		  * * * 
//		    * * 
//		      * 
		    for(int i = 1; i<=4; i++) {
		    	for(int j = i;j<=4;j++) {
		    		System.out.print("*"+" ");
		    	}
		    	System.out.println();
		    	for(int k =1;k<=i; k++) {
		    		System.out.print("  ");
		    	}
		    }

	}

}
