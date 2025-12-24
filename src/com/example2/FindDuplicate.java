package com.example2;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List<Integer> li = Arrays.asList(1,36,65,96,98,36,65);
		
		
//		Set<Integer> dup = li.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
//				.entrySet().stream().filter(n->n.getValue()>1).map(en->en.getKey()).collect(Collectors.toSet());
//		
		
		Set<Integer> du = li.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
				      .entrySet().stream().filter(n->n.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toSet());
		
		System.out.println(du);
		
	}

}
