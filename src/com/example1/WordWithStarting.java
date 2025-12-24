package com.example1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class WordWithStarting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List<String> str = Arrays.asList("apple","orange","grape","gray","ork","hak");
		
		
		List<String> w =str.stream().filter(n->n.toLowerCase().startsWith("g")).collect(Collectors.toList());
		
		//str.stream().filter(n->n.startsWith("g")).forEach(n->System.out.println(n));
		
		
	
		
		System.out.println(w);
	}

}
