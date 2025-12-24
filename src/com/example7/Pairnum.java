package com.example7;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class Pairnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> li = Arrays.asList(2,7,3,6,10,9,5,3,9);
		
		int target = 9;
		
		findPair(li,target);
		
	}
	
	public static void findPair(List<Integer> li ,int target) {
		
		Set<Integer> seen = new HashSet<>();
		Set<String> pri = new HashSet<>();
		
		
		for(int  num : li) {
			
			int com = target - num;
			
			if(seen.contains(com)) {
				
				int l = Math.min(num, com);
				int h = Math.max(num, com);
				
				
				String pa = l + "," + h;
				
				if(!pri.contains(pa)) {
					System.out.println("pair" + l +" " + h);
					
					pri.add(pa);
				}
				
			}
			
			seen.add(num);			
			
		}	
		
	}

}
