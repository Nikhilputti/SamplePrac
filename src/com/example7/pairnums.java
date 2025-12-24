package com.example7;

import java.util.Arrays;
import java.util.List;

public class pairnums {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<Integer> nums = Arrays.asList(2,3,5,4,6,8);
		
		int target = 9;
		
		for(int i =1; i<nums.size();i++) {
			for(int j= i+1; j< nums.size(); j++) {
				if(nums.get(i) + nums.get(j) == target) {
					
					System.out.println(nums.get(i) + "+"  + nums.get(j) + "=" + target);
				}
			}
		}
		

	}

}
