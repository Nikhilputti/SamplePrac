package com.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class RevSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List<Integer> num = Arrays.asList(20,36,56,72,84,92,83,90);
		
		// num.stream().sorted(Comparator.reverseOrder()).forEach( n->System.out.println(n));
		
		
		List<Integer> rev = num.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		
		System.out.println(rev);
		
		
	}

}
