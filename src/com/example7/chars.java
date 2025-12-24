package com.example7;

public class chars {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "1a2b3c";
		
		StringBuilder str = new StringBuilder();
		
		for(int i =0; i<s.length(); i +=2) {
			int count = Character.getNumericValue(s.charAt(i));
			
			char ch = s.charAt(i+1);
			
			
			for(int j=0; j<count; j++) {
				
				str.append(ch);
			}
			
		}
		
		System.out.println(str.toString());

	}

}
