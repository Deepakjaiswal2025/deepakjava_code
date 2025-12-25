import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
public class CountVowelsAndConsonate {
	public static void main(String[] args) {
		System.out.println("take Input from usser");
		Scanner sc = new Scanner(System.in);
		 String str = sc.nextLine();
		 
		 countVCon(str);
		
	}
	public static void countVCon(String s) {
		s = s.toLowerCase();
		int vowels = 0, consonante = 0;
		/*
		 * Approach One
		 * for(int i=0;i<s.length();i++) { if("aeiou".indexOf(s.charAt(i))!=-1) {
		 * vowels++; }else if(Character.isLetter(s.charAt(i))) { consonante++; } }
		 * System.out.println("VOWELS : "+vowels+" CONSONANTE : "+consonante);
		 
		 */	
	
	 // Approach 2 using HashSet
	Set<Character>set = new HashSet<Character>();
			set.add('a');
			set.add('e');
			set.add('i');
			set.add('o');
			set.add('u');
			
		for(int i=0;i<s.length();i++) {
			
			if(set.contains(s.charAt(i))) {
				vowels++;
			}
			else consonante++;
				
		}
		System.out.println("VOWELS : "+vowels+" CONSONANTE : "+consonante);
			
	
	}
	

}
