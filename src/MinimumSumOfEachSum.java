import java.util.Arrays;

public class MinimumSumOfEachSum {

	public static void main(String[] args) {
		int[] arr = {5,3,1,8,4,2,6, 9,10};
		System.out.println("Before sorting");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
        System.out.println();
		Arrays.sort(arr);
		int sum=0;
			for(int i=0;i<arr.length;i+=2) { // 1 2 3 4 5 6  8 9 10
				sum+=arr[i];
			}
			
//			if(arr.length % 2==0) {
//				System.out.println(sum);
//			}else System.out.println(sum+arr[arr.length-1]);			
//		
			System.out.println(sum);
	}

}
