package com.example1;

import java.util.Arrays;
import java.util.List;

public class FindStr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String[] arr = {"apple", "banana", "orange"};
		
		String target = "banan";
		
		
		List<String> st = Arrays.asList(arr);
		
		
		//String word =
				st.stream().filter( s->s.equals(target)).forEach(n->System.out.println(n));
				
		
	}

}
