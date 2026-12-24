package stringPrograms;

import java.util.Scanner;

public class PasswordValidate {
	
 public static void main(String[] args) {
	
	 Scanner sc = new Scanner(System.in);
	 
	 System.out.println("Enter The Password: ");
	 String pwd = sc.nextLine();
	 
	 if(isvalidatePassword(pwd)) {
		 
		 System.out.println(pwd+ " is valid password ");
	
	 }else {
			 
			 System.out.println(pwd+ " is not a valid password ");
	 }
	 
	 sc.close();
}
	
	


public static boolean isvalidatePassword(String pwd) {
	
	if(pwd.length() < 0 && pwd.length() > 50) {
		
		return false;
	}
	
	int ucase = 0, lcase = 0, digit = 0, schar = 0;
	
	for(int i = 0; i < pwd.length(); i++) {
		
		char c = pwd.charAt(i);
		
		if(c >= 'A' && c <= 'Z') {
			
			ucase++;
			
		}else if(c >= 'a' && c <= 'z') {
			
			lcase++;
			
		}else if(c >= '0' && c <= '9') {
			
			digit++;
			
		}else {
			
			schar++;
		}
		
	}
	return ucase > 0 && lcase > 0 && digit > 0 && schar > 0;
}

}
