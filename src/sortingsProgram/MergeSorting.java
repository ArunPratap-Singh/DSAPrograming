package sortingsProgram;

import java.util.Arrays;

public class MergeSorting {
	
	public static void main(String[] args) {
		
		int[] a = {45, 12, 89, 23, 5, 67, 34, 10};
		
		System.out.println("Before Sorting: " +Arrays.toString(a));
		
		divide(a, 0, a.length - 1);
		
		System.out.println("==================");
		
		System.out.println("After Sorting: " +Arrays.toString(a));
	}
	
	public static void divide(int [] a, int start, int end) {
		
		if(start < end) {
			
			int mid = start+(end - start)/2;
					  divide(a, start, mid);
					  divide(a, mid + 1, end);
					  mergeSort(a, start, mid, end);
					  
		}
	}
	
	public static void mergeSort(int [] a, int start, int mid, int end) {
		
		int [] merged = new int[end - start + 1];
		
		int index1 = start, index2 = mid + 1, index3 = 0;
		
		while(index1 <= mid && index2 <= end) {
			
			if(a[index1] <= a[index2]) {
				
				merged[index3++] = a[index1++];
				
			}else {
				
				merged[index3++] = a[index2++];
				
			}
		}
		
		while(index1 <= mid)
			
			merged[index3++] = a[index1++];
		
		while(index2 <= end)
			
			merged[index3++] = a[index2++];
		
		for(int i = start, j = 0; j < merged.length; i++, j++) {
			
			a[i] = merged[j];
		}
	}

}
