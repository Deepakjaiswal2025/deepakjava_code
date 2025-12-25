
public class MissingNumber {
	public static void main(String[] args) {
		int n=6;
        int[] arr = {1,4,2,3,6};
        int x1 =1, x2 = 1;
        for(int i=0;i<n-1;i++) {
        	x1 = x1^arr[i];
        	x2^=(i+1);
        }
        x2^=n;
        System.out.println(x1^x2);
	}
}
