package com.example2;

import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeating {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String st = "Maharastra".toLowerCase();
		
		
		Optional<Character> sol = st.chars().mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()))
				.entrySet().stream().filter(m -> m.getValue() == 1).map(n -> n.getKey()).findFirst();
		
		
		System.out.println(sol.get());
		
		
		//sol.forEach (Cha -> System.out.println(Cha + "     " + fre));

	}

}
 