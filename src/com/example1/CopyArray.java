package com.example1;

import java.util.Arrays;

public class CopyArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int[] arr1 = {2,4,6,8,9};
		
		int [] arr2 = {3,5,9};
		
//		int [] arr2 = Arrays.copyOf(arr1, arr1.length);
	
//		System.out.println(Arrays.toString(arr2));

		
		int [] temp = arr2;
		
		arr2 =arr1;
		
		arr1 = temp;
		
		//System.out.println(arr1);
		
		System.out.println(Arrays.toString(arr2));
		
		System.out.println(Arrays.toString(arr1));
		
	}

}
