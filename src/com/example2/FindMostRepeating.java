package com.example2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindMostRepeating {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "Maharastravalee";
		
		
//		Optional<Object> str = s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
//				.entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey);
		
		
		
		String str = Arrays.stream(s.split("")).collect(Collectors.groupingBy(n->n,Collectors.counting()))
			   .entrySet().stream().max(Comparator.comparingLong(n->n.getValue())).map(Map.Entry::getKey).orElse("novalue");
		
		
		System.out.println(str);
	}

}
