package com.example3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;


public class LongestString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<String> str = Arrays.asList("mango","apple","Grapes");
		
		
		String s = str.stream().max(Comparator.comparingInt(String::length)).orElse(null);
		
		System.out.println(s);
		
		

	}

}