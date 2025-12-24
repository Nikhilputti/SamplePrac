package com.example2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MergeTwoString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		List<Integer> l1 = Arrays.asList(2,6,8);
		
		List<Integer> l2 = Arrays.asList(3,6,9);
		
		
//		List<Integer> l3 = Stream.concat(l1.stream(), l2.stream()).collect(Collectors.toList());
//		
//		System.out.println(l3);
		
		
		List<Integer> l4 = l1.stream().filter(l2::contains).collect(Collectors.toList());
		System.out.println(l4);
		
		
	}

}
