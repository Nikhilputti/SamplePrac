package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Distect {
	
public static void main (String[] args) {
		
		List<Integer> num = new ArrayList<>(Arrays.asList(30,25,34,86,63,82,96,94,98,96,82,98));
		
		
		//List<Integer> n = num.stream().distinct().collect(Collectors.toList());
		
		
		long n = num.stream().distinct().count();
		System.out.println(n);
		
}

} 
