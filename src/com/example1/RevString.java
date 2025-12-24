package com.example1;

public class RevString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s= "Hello";
		
		String rv = " ";
		
		for(int i = s.length()-1; i >= 0; i--) {
			
			rv  += s.charAt(i);
			
			
			
		}
		
		System.out.println(rv);
	}
	
	
	

	}

