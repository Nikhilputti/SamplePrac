package com.example2;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFrequency {

	public static void main(String[] args) {
		
		String s = "Hello Welcome to the world of Java, Welcome";
		
		String [] st = s.split(" ");
		
		
//		Map<Character,Long> val = s.chars().mapToObj(c -> (char)c).filter(su ->su != ' ')		
//				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
//		val.forEach((w,f) -> System.out.println("words : " + w + " Frequency : " + f));
		
		
		Map<String,Long> vl = Arrays.stream(st).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		vl.forEach((wor,coun) -> System.out.println("Word  : " + wor + "   -> Count : " + coun));
		
		
	}

}
