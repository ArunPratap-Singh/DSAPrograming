package stringPrograms;

import java.util.Scanner;

public class CountOfPalindromicSubstring {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter String: ");
		String s = sc.nextLine();
		
		int total = getCountOfTotalPalindromicSubstring(s);
		
		System.out.println("Total Palindromic subtring are: " +total);
		
		sc.close();
	}
	
	public static int getCountOfTotalPalindromicSubstring(String s) {
		
		int total = 0;
		
		for(int i = 0; i < s.length(); i++) {
			
		total+= expandAroundCentre(s, i, i);
		total+=	expandAroundCentre(s, i, i+1);
		
		}
		
		return total;
	}
	
	public static int expandAroundCentre(String s, int start, int end) {
		
		int count = 0;
		
		while(start >= 0 && end < s.length() && s.charAt(start) == s.charAt(end)) {
			
			start--;
			end++;
			count++;
			
		}
		return count;
	}

}
