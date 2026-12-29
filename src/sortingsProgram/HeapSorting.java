package sortingsProgram;

import java.util.Arrays;

public class HeapSorting {
	
	public static void main(String[] args) {
		
		int[] a = {45, 12, 89, 23, 5, 67, 34, 10};
		
		System.out.println("Before Sorting: " +Arrays.toString(a));
		
		heapSort(a);
		
		System.out.println("==================");
		
		System.out.println("After Sorting: " +Arrays.toString(a));
	}
	
	public static void heapSort(int [] a) {
		
		int n = a.length;
		
		for(int i = n/2-1; i >= 0; i--) 
			
			heapify(a, i, n);
			
				
		for(int i = n - 1; i >= 0; i--) {
			
			swap(a, 0, i);
			heapify(a, 0, i);
		}
	}
	
	public static void heapify(int [] a, int i, int n) {
		
		int max = i;
		
		int left = 2*i+1, right = 2*i+2;
		
		if(left < n && a[left] > a[max]) 
			
			max = left;
			
		if(right < n && a[right] > a[max])
			
			max = right;
		
		if(max!=i) {
			
			swap(a, max, i);
			heapify(a, max, n);
			
		}
		
	}
	
	public static void swap(int [] a, int i, int j) {
		
		int temp = a[i];
		a[i] = a[j];
		a[j] = temp;
		
	}

}
