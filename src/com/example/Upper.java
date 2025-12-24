package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Upper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<String> st = new ArrayList(Arrays.asList("Sri", "Jai","Rag"));
		
		
	//ist<String> USt = st.stream().map(n-> n.toUpperCase()).collect(Collectors.toList());
		
		
		st.stream().map(n-> n.toUpperCase()).forEach(n-> System.out.println(n));
		
		
	//ystem.out.println(USt);

	}

}
