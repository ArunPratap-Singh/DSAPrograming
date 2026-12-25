package stringPrograms;

import java.util.Scanner;

public class Palindrome1 {
	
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
		
		s.toLowerCase();
		int start = 0, end = s.length()-1;
		
					
			while(start < end) {
			
				if(s.charAt(start)!=s.charAt(end))
				
				return false;
			
				start++;
				end--;
			
			}
			return true;
		
		
	}

}
