package com.example4;


public class StringPalindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String st = "madam";
		
		boolean isPalindrom = true;
	
		
//		int start = 0;
//		
//		int end = st.length() -1;
//		
//		while(start < end)
//		{
//			
//		if(st.charAt(start) != st.charAt(end)) {
//			
//			//System.out.println("not Palin");
//			
//			isPalindrom = false;
//			
//			break;
//		}
//		 
//		start++;
//		
//		end--;
//		
//		}
//	
//
//	if(isPalindrom)
//		
//		System.out.println("IsPalindrome");
//	
//	else
//		System.out.println("NotPalindrom");
//		
	//}
	
	
	String s = new StringBuilder(st).reverse().toString();
	
	if(isPalindrom) {
		System.out.println("isPalindrom");
	}
	else
		System.out.println("notPalindrom");
	
	}
}
