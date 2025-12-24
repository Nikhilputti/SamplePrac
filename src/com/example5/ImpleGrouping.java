package com.example5;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ImpleGrouping {
	
	
	public static void main(String[] args) {
		
		
		List<GrpingByTwoFields> grp = List.of(new GrpingByTwoFields("Mah",24,"Hyd","Male"),
				new GrpingByTwoFields("Mahi",23,"Beg","Female"),
				new GrpingByTwoFields("Jai",25,"Hyd","Male"),
				new GrpingByTwoFields("Srii",25,"Hyd","Female"),
				new GrpingByTwoFields("Rag",24,"Beg","Male")
				);
		
		
		Map<String,Long> data = grp.stream()
				.collect(Collectors.groupingBy(e -> e.getLocation() + "-" + e.getGender() , Collectors.counting()));
		
		
		data.forEach((k, v) -> {
			
			String[] val = k.split("-");
			
			System.out.println(val[0]  + ", " +val[1] + " , " +"count " +v);
		});
		
		
		//System.out.println(data));
	}

}

