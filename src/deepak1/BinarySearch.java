package deepak1;

import java.util.Scanner;

public class BinarySearch { // find index of target element
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i =0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int target = sc.nextInt();
		int index = binarySearch(arr, n,target);
		System.out.println("Index of target vale: "+ index);
		
	}
	public static int binarySearch(int[] arr, int n, int target) {
		int st=0, end= n-1;
		while(st<=end) {
			int mid = st+(end-st)/2;
			if(arr[mid]==target) {
				return mid;
			}
			else if(arr[mid]<target) {
				st = mid+1;
			}else {
				end = mid-1;
			}
		}
		return -1;
	}

}
