package stringPrograms;

public class LengthWithoutLengthMethod {

	public static void main(String[] args) {
		
		String s = "Mohan";
		int count = 0;
		
		for(char c : s.toCharArray()) {
			
			count++;
		}
		System.out.println("Length is: " +count);

	}
	
	
}
