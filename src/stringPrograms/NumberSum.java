package stringPrograms;

import java.util.Scanner;

public class NumberSum {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter String: ");
		String s = sc.nextLine();
		
		int sum = getNumberSum(s);
		
		System.out.println("Number is: " +sum);
		
		sc.close();
	} 
	
	public static int getNumberSum(String s) {
		
		int num = 0, sum = 0;
		
		for(int i = 0; i < s.length(); i++) {
			
			char c = s.charAt(i);
			
			if(c >= '0' && c <= '9') {
				
				num = num*10+(c-48);
			}else {
			
				sum+=num;
				num = 0;
			}	
		}
		return sum+num;
	}

}
