package com.example7;

public class Matrix {
	
	public static void main(String[] args) {
	
	int[][] n1 = {{1,2,3}, {4,5,6}};
	
	int[][] n2 = {{6,9,10}, {6,9,10}};
	
	int row = n1.length;
	
	int col =n1[0].length;
	
	int[][] sum = new int[row][col];
	
	
	for(int i =0; i < n1.length; i++) {
		
		for(int j=0; j< col; j++) {
			
			sum[i][j] = n1[i][j] + n2[i][j];
		}
	}
	
	
	
	for(int v =0; v<sum.length; v++) {
		
		
		for(int j =0; j<sum[0].length; j++) {
			
			System.out.print(sum[v][j] + " ");
		}
		
		System.out.println();
	}
	
}
	
	
}
