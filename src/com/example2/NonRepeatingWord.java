package com.example2;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NonRepeatingWord {
	
	
	public static void main(String[] args) {
		
	String str = "Hi man is we are ok hi man";
	
	
	//String [] sol = str.split(" ");
	
	
	String sol = Arrays.stream(str.split(" ")).map(m->m.toLowerCase()).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new ,Collectors.counting()))
			.entrySet().stream().filter(m->m.getValue() ==2).map(Map.Entry::getKey).findFirst().orElse("No Non repting");
		
		System.out.println("First Non rep : " + sol);
		
		
	}

}
