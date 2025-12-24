package com.example8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TwoListContain {
	
	public static void main(String[] args) {
		
		List<Integer> a = Arrays.asList(3,5,6,7,9);

		List<Integer> b = Arrays.asList(3,7,5,8,9);
		
		
		
		List<Integer> nums = a.stream().filter(n-> !b.contains(n))
				             .collect(Collectors.toList());
		
		
		
		
		System.out.print(nums);
		
	}

	

}
