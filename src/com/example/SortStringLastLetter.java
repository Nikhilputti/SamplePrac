package com.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortStringLastLetter {
	
	
	public static void main(String[] args) {
		
		
		List<String> str = Arrays.asList("abc", "pqo","ave","smj","jvr");
		
		
		List<String> st = str.stream().sorted(Comparator.comparing(s -> s.charAt(s.length()-1)))
				.collect(Collectors.toList());
		
		
		System.out.println(st);
		
	}

}
