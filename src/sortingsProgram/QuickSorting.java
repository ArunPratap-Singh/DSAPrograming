package sortingsProgram;

import java.util.Arrays;

public class QuickSorting {
	
	public static void main(String[] args) {
		
		int[] a = {45, 12, 89, 23, 5, 67, 34, 10};
		
		System.out.println("Before Sorting: " +Arrays.toString(a));
		
		quickSort(a, 0, a.length - 1);
		
		System.out.println("============");
		
		System.out.println("After Sorting: " +Arrays.toString(a));
	}
	
			
	public static void quickSort(int []a, int start, int end) {
		
		if(start < end) {
			
			int pivotIndex = getPivotIndex(a, start, end);
							 quickSort(a, start, pivotIndex-1);
							 quickSort(a, pivotIndex+1, end);
							 
		}
	}
	
	public static int getPivotIndex(int [] a, int start, int end) {
		
		int mid = start+(end - start)/2;
		
		int pivot = a[mid];
		
		swap(a, mid, end);
		
		int i = start - 1, j = start;
		
		while(j < end) {
			
			if(a[j] < pivot) {
				
				i++;
				
				swap(a, i, j);
			}
			j++;
		}
		swap(a, i+1, end);
		return i+1;
	}
	
	public static void swap(int [] a, int i, int j) {
		
		int temp = a[i];
		a[i] = a[j];
		a[j] = temp;
		
	}

}
