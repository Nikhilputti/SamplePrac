package com.example3;

import java.util.Arrays;


public class FindOccuranceCharc {

	public static void main(String[] args) {
		
		String [] str = {"apple", "banana","orange"};
		
		char t = 'a';
		
		long num = Arrays.asList(str).stream().flatMapToInt(String::chars).mapToObj(c->(char)c)
				.filter(n->n == t).count();
	
		
		System.out.println(num);
			
	}

}
