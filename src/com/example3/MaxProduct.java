package com.example3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MaxProduct {
	
	
	public static void main(String[] args) {
		
		int[] n = {2,5,6,9,8};
		
		List<Integer> num = Arrays.stream(n).boxed().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		
		
		
		int pro = num.get(0) * num.get(1);
		
		
		System.out.println(pro);
	}

}
