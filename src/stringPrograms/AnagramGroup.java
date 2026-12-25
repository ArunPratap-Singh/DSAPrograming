package stringPrograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnagramGroup {

	public static void main(String[] args) {
		
	String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
	
	List<List<String>> result = groupByAnagram(strs);
	
	System.out.println("Grouped Anagrams: ");
	
	for(List<String> group : result) {
		
		System.out.println(group);
	}
		
	}
	
	public static List<List<String>> groupByAnagram(String [] strs){
		
		Map<String, List<String>> m = new HashMap<>();
		
		for(String s : strs) {
			
			char [] c = s.toCharArray();
			
			Arrays.sort(c);
			
			String key = new String(c);
			
			List<String> l = m.getOrDefault(key, new ArrayList<>());
			
			l.add(s);
			
			m.put(key, l);
			
		}
		return new ArrayList<>(m.values());
	}
}
