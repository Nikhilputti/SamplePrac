package com.example2;

import java.util.Arrays;
import java.util.List;

public class Pstream {
	
public static void main(String[] args) {
		
		
		List<Integer> n = Arrays.asList(24,46,78,83,86,94);
		
		
		
		int num = n.parallelStream().mapToInt(Integer::intValue).sum();
		
		System.out.println(num);
}

}
