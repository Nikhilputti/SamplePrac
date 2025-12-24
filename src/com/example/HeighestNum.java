package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class HeighestNum {

	public static void main (String[] args) {
		
		List<Integer> num = new ArrayList<>(Arrays.asList(30,25,34,86,63,82,96,94,98));
		
		
		Optional<Integer> n =num.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
	
		
		
		System.out.println(n.get());
	}
	
}
