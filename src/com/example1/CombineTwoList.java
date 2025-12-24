package com.example1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CombineTwoList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List<Integer> n = Arrays.asList(34,65,82,86,92);
		
		List<Integer> m = Arrays.asList(28,56,87,92,96);
		
		
		List<Integer> com = Stream.concat(n.stream(), m.stream()).collect(Collectors.toList());
		//  m.addAll(n);
		
		System.out.println(com);
	
	}
}
