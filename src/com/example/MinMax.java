package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MinMax {
	
public static void main (String[] args) {
		
		List<Integer> num = new ArrayList<>(Arrays.asList(30,25,34,86,63,82,92,94));
	
		
		Integer n = num.stream().max(Comparator.naturalOrder()).get();
		
		
//	List<Integer> sort = num.stream().filter(n -> n%2 == 0).collect(Collectors.toList());

		
//		Optional<Integer> m = num.stream().max((a,b) -> Integer.compare(a, b));
//		
//		System.out.println(m.get());
		
		
		
	System.out.println(n);

}

}
