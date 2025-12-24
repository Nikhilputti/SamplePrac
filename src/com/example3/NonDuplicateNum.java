package com.example3;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class NonDuplicateNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List<Integer> num = Arrays.asList(2,28,16,27,27,54,54,82,94,94);
		
		
		List<Integer> n = num.stream().collect(Collectors.groupingBy(v->v,Collectors.counting()))
				.entrySet().stream().filter(v->v.getValue()==1).map(Map.Entry::getKey).collect(Collectors.toList());
		
	
		
		System.out.println(n);
	}

}
