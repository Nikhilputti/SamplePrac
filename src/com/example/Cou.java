package com.example;

import java.util.Arrays;
import java.util.List;

public class Cou {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<Integer> num = Arrays.asList(2,5,6,18,28,62,98);
		
		
		Long m = num.stream().filter(n->n > 15).count();
				
				System.out.println(m);

	}  

}
