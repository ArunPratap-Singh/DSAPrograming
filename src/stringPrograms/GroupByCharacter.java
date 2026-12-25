package stringPrograms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupByCharacter {
	
	public static void main(String[] args) {
		
		String [] strs = {"bat", "eat", "ball", "ear", "apple", "book", "axe"};
		
		groupByFirstCharacter(strs);
		
	}
	
	public static void groupByFirstCharacter(String [] strs) {
		
		Map<Character, List<String>> m = new HashMap<>();
		
		for(String s : strs) {
			
			char key = s.charAt(0);
			
			List<String> l = m.getOrDefault(key, new ArrayList<>());
			
			l.add(s);
			
			m.put(key, l);
		}
		System.out.println(m);
		System.out.println(m.keySet());
		System.out.println(m.values());
	}

}
