package deepak1;
import java.util.ArrayList;
import java.util.*;
public class UnionOfTwoSortedArray {
  public static void main(String[] args) {
	  int[] a = {1,2,4,6};
	  int[] b = {2,3,5,7};
	  int n = a.length;
	  int m = b.length;
	  Arrays.sort(a);
	  Arrays.sort(b);
	  
	  // for storing union of two array
	  ArrayList<Integer>list = new ArrayList<>();
	  int i=0, j=0;
	  while(i<n && j<m) {
		  if(a[i]>b[j]) {
			  if(list.isEmpty() || list.get(list.size()-1) !=b[j]) {
				  list.add(b[j]);
			  }
			  j++;
		  }else if(a[i]<b[j]){
			  if(list.isEmpty() || list.get(list.size()-1) !=a[i]) {
				  list.add(a[i]);
			  }
			  i++;
		  }
		  else {
			  if(list.isEmpty() || list.get(list.size()-1) !=b[j]) {
				  list.add(b[j]);
			  }
			  j++;
			  i++;
		  }
	  }
	  while(i<n) {
		  if(list.isEmpty() || list.get(list.size()-1) !=a[i]) {
			  list.add(a[i]);
		  }
		  i++;
	  }
	  while(j<m) {
		  if(list.isEmpty() || list.get(list.size()-1) !=b[j]) {
			  list.add(b[j]);
		  }
		  j++;
	  }
	  
	  System.out.println("union of two sorted array");
	  for(int val:list)
		  System.out.print(val+" ");
	  System.out.println();
	  
	  System.out.println("program is succesfully executed...");
  }
}
