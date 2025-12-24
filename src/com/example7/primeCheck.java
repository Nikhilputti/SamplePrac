package com.example7;

public class primeCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int count = 0;
		
		int n=2;
		
		while(count< 10) {
			
			if(isPrime(n)) {
				System.out.println(n);
				
				count++;
				
			}
			
			n++;
		
		}
		
		
	}
		
		
		public static boolean isPrime(int num) {
			
			if(num < 2) return false;
			
			for(int i = 2; i < num/2; i ++) {
				
				if(num%i == 0) 
				return false;
				}

				return true;
				
			}
		
			
	}
		
		
		
		
//		int n = 98;
//	
//		boolean m = true;
//		
//		for(int i =2; i <= n/2; i++) {
//			
//		
//			if(n%i == 0) {
//				m = false;
//			}	
//		}
//		
//		if(m) {
//			System.out.println("Prime");
//			
//		}
//		else
//			System.out.println("notPrime");
//	}

	

