package stringPrograms;

import java.util.Scanner;

public class MergeTwoStringAlternatively {
	
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Word1: ");
		String word1 = sc.nextLine();
		
		System.out.println("Enter Word2: ");
		String word2 = sc.nextLine();
		
		String result = mergeAlternatively(word1, word2);
		
		System.out.println("Merged String is: " +result);
		
		sc.close();
		
	}
	
	public static String mergeAlternatively(String word1, String word2) {
		
		StringBuilder s = new StringBuilder();
		
		int i;
		for(i = 0; i < word1.length() && i < word2.length(); i++) {
			
			s.append(word1.charAt(i)).append(word2.charAt(i));
		}
		s.append(word1.substring(i)).append(word2.substring(i));
		return s.toString();
	}

}
