package stringPrograms;

import java.util.Scanner;

public class LengthOfLongestSubstring {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter String: ");
		String s = sc.nextLine();
		
		int Maxlength = getLengthOfLongestPalindromicSubstring(s);
		
		System.out.println("Max Length is: " +Maxlength);
		
		sc.close();
		
	}
	
	public static int expandAroundCenter(String s, int start, int end) {
		
		while(start >= 0 && end < s.length() && s.charAt(start) == s.charAt(end)) {
			
			start--;
			end++;
		}
		return end-start-1;
	}
	
	public static int getLengthOfLongestPalindromicSubstring(String s) {
		
		int maxLen = 0;
		
		for(int i = 0; i < s.length(); i++) {
			
			int l1 = expandAroundCenter(s, i, i);
			int l2 = expandAroundCenter(s, i, i+1);
			
			int temp = Math.max(l1, l2);
			if(temp > maxLen) 
				
				maxLen = temp;
						
		}
		return maxLen;
	}
	
	

}
