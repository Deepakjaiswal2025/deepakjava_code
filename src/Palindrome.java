import java.util.Scanner;

public class Palindrome { // Two pointer
	
	// String s = "a1b2@b1a";
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Take a input frome usser");
		String s = sc.nextLine();
		boolean result = isPalindrome(s);
		if(result) {
			 System.out.println("Given String is palindrome");
		}else System.out.println("Given String is not palindrome");
		
	
	}
	public static boolean isPalindrome(String s){
        int i=0, j = s.length()-1;
        while(i<j){
        	if(!Character.isLetter(s.charAt(i))) {
        		i++;
        	}else if(!Character.isLetter(s.charAt(j))) {
        		j--;
        	}
            else{
               if(Character.toLowerCase(s.charAt(i))!= Character.toLowerCase(s.charAt(j)))
                return false;
                i++;
                j--;
               
            }
             
         }
        return true;
     }
 
}
