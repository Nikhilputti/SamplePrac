package com.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List<String> str = Arrays.asList("sri","ramram","jaisri","veer","krish");
		
		
		//List<String> s = str.stream().sorted(Comparator.comparingInt(String::length)).collect(Collectors.toList());
		
		//List<String> s = str.stream().sorted(Comparator.comparingInt(String::length)).collect(Collectors.toList());
		
		
		List<String> s = str.stream().sorted(Comparator.comparingInt(String::length).reversed()).collect(Collectors.toList());
		System.out.println(s);
	}

}
