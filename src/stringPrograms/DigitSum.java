package stringPrograms;

import java.util.Scanner;

public class DigitSum {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter String: ");
		String s = sc.nextLine();
		
		int sum = getDigitSum(s);
		
		System.out.println("Sum is: " +sum);
		
		sc.close();
	}
	
	public static int getDigitSum(String s) {
		
		int sum = 0;
		
		for(int i = 0; i < s.length(); i++) {
			
			char c = s.charAt(i);
			
			if(c >= '0' && c <= '9') {
				
				sum = sum + (c-48);
			}
		}
		return sum;
	}

}
