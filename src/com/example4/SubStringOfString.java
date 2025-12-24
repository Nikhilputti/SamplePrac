package com.example4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubStringOfString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String s = "abcde";
		
		
	  List<String>  res = new ArrayList<>();
		
		for(int i=0; i<s.length(); i++) {
			
			for(int j=i+1; j<s.length(); j++) {
				
				String sub = s.substring(i,j);
				
				
				char[] chars = sub.toCharArray();
				
				Arrays.sort(chars);
				
				
				res.add(new String(chars));
						
				
			}
		}
		
		
		for(String str:res) {
			System.out.println(str);
		}

	}

}
