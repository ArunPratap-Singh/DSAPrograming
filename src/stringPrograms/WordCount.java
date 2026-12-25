package stringPrograms;

import java.util.Scanner;

public class WordCount {

	public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter String: ");
	String s = sc.nextLine();
	
	int count = getWordCount(s);
	
	System.out.println("Number of words are: " +count);
	
	sc.close();

	}
	
	public static int getWordCount(String s) {
		
		int count = 0;
		
		for(int i=0; i<s.length();i++) {
			
			char c = s.charAt(i);
			
			if(c!=' ' && i == 0 || c!=' ' && s.charAt(i-1) == ' ') {
				
				count++;
				
			}
		}
		return count;
	}

}
