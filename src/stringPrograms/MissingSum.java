package stringPrograms;

import java.util.Scanner;

public class MissingSum {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String: ");
		String s = sc.nextLine();
		
		int sum = getMissingSum(s);
		
		System.out.println("Missing number is: " +sum);
		
		sc.close();

	}
	
	public static int getMissingSum(String s) {
		
		int sum = 0;
		
		for(char c: s.toCharArray())
			
			sum+= c-48;
		
		int n = s.length();
		
		int ActualSum = n*(n+1)/2;
		
		return ActualSum - sum;
	}

}
