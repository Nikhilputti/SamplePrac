package com.example5;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class MapSort {
	
	public static void main(String[] args) {
		
	
		
		Map<String, Integer> map = Map.of("Banana",5, "Apple",12, "Orange",8);
		
		
		Map<String, Integer> sortMap = map.entrySet().stream().sorted(Map.Entry.comparingByValue())
				.collect(Collectors.toMap(
						Map.Entry::getKey,
						Map.Entry::getValue,
						(e1,e2)->e2, 
						LinkedHashMap::new));
		
		System.out.println(sortMap);
		
	}

}
