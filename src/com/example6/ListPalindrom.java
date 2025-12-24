package com.example6;

import java.util.Arrays;
import java.util.List;

public class ListPalindrom {
	
	
	public static boolean isPalindrom(List<Integer> list) {
		
		int left = 0;
		int right = list.size()-1;
		
		
		while(left < right) {
			
			if(!list.get(left).equals(list.get(right))) {
				
				return false;
			}
			
			left++;
			right--;
			
		}
		
		return true;
	}
	
	
	public static void main(String[] args) {
		
		
		List<Integer> l1 = Arrays.asList(1,2,3,2,1);
		List<Integer> l2 = Arrays.asList(1,2,3,4,5);
		
		
		System.out.println("ispalindrom : " + isPalindrom(l1));
		
		
	}
}
