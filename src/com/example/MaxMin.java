package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MaxMin {
	
	public static void main(String[] args) {
		
		
		List<Integer> n = Arrays.asList(24,46,78,83,86,94);
		
		
		Optional<Integer> hig = n.stream().max(Integer::compareTo);
		
		Optional<Integer> low = n.stream().min(Integer::compareTo);
		
		
		//Optional<Integer> low = n.stream().min(Integer::compreTo);
		
		
		System.out.println(hig);
		
		System.out.println(low);
		
		low.ifPresent(m -> System.out.println("Min :" +m));
		hig.ifPresent(m-> System.out.println("Max :" + m));
		
		
	}

}
