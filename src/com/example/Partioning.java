package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Partioning {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<Integer> num = new ArrayList<>(Arrays.asList(30,25,34,86,63,82,96,94,98,96,82,98));
		
		
		Map<Boolean,List<Integer>> par = num.stream().collect(Collectors.partitioningBy(n-> n%2 ==0));
		
		
	//	System.out.println(par);
		
		List<Integer> even = par.get(true);
		
		List<Integer> odd = par.get(false);
		
		System.out.println(even);
		System.out.println(odd);
		
		 

	}

}
 