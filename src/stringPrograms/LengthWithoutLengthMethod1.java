package stringPrograms;

public class LengthWithoutLengthMethod1 {
	
	public static void main(String[] args) {
		
		String s = "Mohan";
		
		int count = 0;
		
		for(int i = 0; ;i++) {
			
			try {
			char c = s.charAt(i);
			count++;
			
			}catch(Exception e) {
				
				break;
			}
		}
		System.out.println("Length is: " +count);
	}

}
