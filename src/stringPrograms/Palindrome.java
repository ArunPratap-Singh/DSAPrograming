package stringPrograms;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter String: ");
		String s = sc.nextLine();
		
		if(isPalindrome(s)) {
			
			System.out.println(s+ " is Palindrome");
		}else {
			
			System.out.println(s+ " is not Palindrome");
		}
		sc.close();

	}
	
	public static boolean isPalindrome(String s) {
		
		String rev = "";
		
		for(int i = 0; i < s.length(); i++) {
			
			char c = s.charAt(i);
			
			rev = c + rev;
		}
		return s.equalsIgnoreCase(rev);
	}

}
