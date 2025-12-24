package com.example2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Top3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<Integer> n = Arrays.asList(24,46,78,83,86,94);
		
		
		List<Integer> m =  n.stream().sorted(Comparator.reverseOrder()).limit(3).collect(Collectors.toList());
		
		System.out.println(m);
 
	}

}
