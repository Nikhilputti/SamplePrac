package com.example5;

import java.util.Arrays;
import java.util.List;

public class MulAllList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List<Integer> li = Arrays.asList(3,5,7,9,8);
		
		
		int sum = li.stream().reduce(1,(n,m) -> n*m);
		System.out.println(sum);
	}
	
	//System.out.println(sum);

}


