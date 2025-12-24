package com.example5;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> num = Arrays.asList(5,8,65,52,97,93);
		
		//List <Integer> n = num.stream().sorted(Comparator.naturalOrder()).collect(Collectors.toList());
		
		List <Integer> n = num.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		
		System.out.println(n);
		
	}

}
