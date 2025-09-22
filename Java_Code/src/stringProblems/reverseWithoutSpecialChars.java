package stringProblems;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class reverseWithoutSpecialChars {

	public static void main(String[] args) {
		
		reverseChars("har%pr&ee@t!");
	}
	
	public static void reverseChars(String input) {
		
		char[] chars = input.toCharArray();
		StringBuilder sb = new StringBuilder();
		int num = 0;
		Map<Integer, Character> map = new TreeMap<>();
		for(char ch : chars) {
			if(Character.isAlphabetic(ch)) {
				sb.append(ch);
			} else {
				map.put(num, ch);
			}
			num++;
		}
		sb.reverse();
		
		for(Map.Entry<Integer, Character> entry: map.entrySet()) {
			int n = entry.getKey();
			char c = entry.getValue();
			sb.insert(n, c);
			
		
		}
		System.out.println(sb.toString());
		
	}

}
