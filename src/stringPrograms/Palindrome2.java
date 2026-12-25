package stringPrograms;

import java.util.Scanner;

public class Palindrome2 {
	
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
		
		int start, end;
		
		if(s.length()%2==1) {
			
			start = s.length()/2;
			end = s.length()/2;
			
		}else {
			
			start = s.length()/2 - 1;
			end = s.length()/2;
		}
		
		while(start >=0 && end < s.length()) {
			
			if(s.charAt(start)!=s.charAt(end)) 
				
				return false;
				
				start--;
				end++;
		}
		return true;
	}

}
