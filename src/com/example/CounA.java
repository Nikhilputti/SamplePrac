package com.example;

import java.util.Arrays;
import java.util.List;

public class CounA {
	
	
	public static void main(String[] args) {
		
		List<Integer> n = Arrays.asList(2,45,64,76,96);
		
		
//		int nu =0;
//		
//		for(int num : n) {
//			
//			nu += num;
//		}
		
		
		Integer m = n.stream().mapToInt(Integer::intValue).sum();
		
		
		System.out.println(m);
	}

}
