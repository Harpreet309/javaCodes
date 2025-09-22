package array_programs;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class countCharacters {

	public static void main(String[] args) {
		count("aabbcdeeffghijkkk");
	}
	
	public static void count(String input) {
		char[] chars = input.toCharArray();
		Map<Character, Integer> map = new HashMap<>();
		for(char ch: chars) {
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
		
		  for(Entry<Character, Integer> entry : map.entrySet()) {
			  if (entry.getValue() > 1) {
				  System.out.println(entry.getKey() + " is: " + entry.getValue());
			  } else {
				  System.out.println(entry.getKey() + " is: " + entry.getValue());
			  }
		  }
	}

}
