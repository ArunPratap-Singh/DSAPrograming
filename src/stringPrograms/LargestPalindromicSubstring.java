package stringPrograms;

import java.util.Scanner;

public class LargestPalindromicSubstring {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter String: ");
		String s = sc.nextLine();
		
		String result = getLargestPalindromicSubstring(s);
		
		System.out.println("Largest Palindromic Substring is: " +result);
		
		sc.close();
	}
	
	public static int expandAroundCentre(String s, int start, int end) {
		
		while(start >= 0 && end < s.length() && s.charAt(start) == s.charAt(end)) {
			
			start--;
			end++;
		}
		return end-start-1;
		
	}
	
	public static String getLargestPalindromicSubstring(String s) {
		
		int max = 0, left = 0, right = 0;
		
		for(int i = 0; i < s.length(); i++) {
			
			int l1 = expandAroundCentre(s, i, i);
			int l2 = expandAroundCentre(s, i, i+1);
			
			int temp = Math.max(l1, l2);
			
			if(temp > max) {
				
				max = temp;
				left = i - (temp-1)/2;
				right = i + temp/2;
			}	
		}
		return s.substring(left, right+1);
	}

}
