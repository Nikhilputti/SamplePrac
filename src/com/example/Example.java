package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example {
	
	
	public static void main (String[] args) {
		
		List<Integer> num = new ArrayList<>(Arrays.asList(30,25,34,86,63,82,92,94));
		
	 
	   List<Integer> sort = num.stream().filter(n -> n%2 == 0).collect(Collectors.toList());
	   

	System.out.println(sort);
		

	}
}
