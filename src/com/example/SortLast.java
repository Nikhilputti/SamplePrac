package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortLast {
	
public static void main (String[] args) {
		
		List<Integer> num = new ArrayList<>(Arrays.asList(30,25,34,86,63,82,92,94));
	
		
		List<Integer> li = num.stream().sorted((a,b) -> Integer.compare(b%10, a%10)).collect(Collectors.toList());
		
		
		System.out.println(li);
}

}
