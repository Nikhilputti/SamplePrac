package com.example3;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindAnagrams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		List<String> words = Arrays.asList("listen","silent","tensil","bat","ball","abt");
		
		Map<String,List<String>> anagram = words.stream().collect(Collectors.groupingBy(word ->{
			char[] chars = word.toCharArray(); 
			Arrays.sort(chars);
			return new String(chars);
		
		}));
		
		
		anagram.values().stream().filter(m->m.size()>1).forEach(System.out::println);

	}

}
