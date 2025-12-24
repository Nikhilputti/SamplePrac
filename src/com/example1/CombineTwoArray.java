package com.example1;

import java.util.Arrays;
import java.util.stream.IntStream;

public class CombineTwoArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int [] n1 = {2,5,8};
		
		int[] n2 = {3,8,9};
		
		int[] n3 = IntStream.concat(Arrays.stream(n1),Arrays.stream(n2)).toArray();
		
		System.out.println(Arrays.toString(n3));

	}

}
