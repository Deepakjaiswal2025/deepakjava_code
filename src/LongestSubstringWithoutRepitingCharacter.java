import java.util.Scanner;
import java.util.HashSet;
public class LongestSubstringWithoutRepitingCharacter {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Take input from usser");
		String str = sc.nextLine();
	    
		System.out.println(longestSubstring(str));
		
	}
	public static int longestSubstring(String s) {
		HashSet<Character> hs = new HashSet<>();
		int maxlen =0, left=0, startIndex=0;;
		for(int right=0;right<s.length();right++) {
			char ch = s.charAt(right);
			while(hs.contains(ch)) {
				hs.remove(s.charAt(left));
				left++;
			}
			hs.add(ch);
			if(right-left+1>maxlen) {
				maxlen = right-left+1;
				startIndex = left;
			}
		}
		System.out.println("Longest SubString Without Repeating Character : "+s.substring(startIndex,startIndex+maxlen) );
		return maxlen;
	}
	

}
