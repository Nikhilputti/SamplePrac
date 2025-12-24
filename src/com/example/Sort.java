package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<Integer> num = Arrays.asList(20,36,56,72,84,92,83,90);
		
		List<Integer> n = num.stream().sorted().collect(Collectors.toList());
		
		System.out.println(n);
		
		
		

	}

}
