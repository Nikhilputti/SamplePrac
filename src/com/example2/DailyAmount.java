package com.example2;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DailyAmount {

	
	public static void main(String[] args) {
		
		
	List<Transaction> trans =Arrays.asList(new Transaction("2025-03-19",3000.0),
			                      new Transaction("2025-03-18",5000.0),
			                      new Transaction("2025-03-18",8000.0));
	
	
	Map<String, Double> val = trans.stream().collect(Collectors.groupingBy(Transaction::getDate ,
			Collectors.summingDouble(Transaction::getPrice)));
	
	
	val.forEach((date, total) -> System.out.println("Date : " + date + "  Total : " + total));
	
	
//	System.out.println(val);
			
			
			
	}	

	
	
}
	

