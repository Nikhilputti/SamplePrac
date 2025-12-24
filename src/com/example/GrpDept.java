package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GrpDept {

	
	public static void main(String[] args) {
		
		List<Employee> details = Arrays.asList(new Employee("Sri","IT"), new Employee("Rag","IT"), new Employee("Jai","Dev"));
		
		Map<String,List<Employee>> data = details.stream().collect(Collectors.groupingBy(Employee::getDept));
		
		
		
		//System.out.print(data);
		data.forEach((dt, em) -> {
			
			System.out.println(dt + " : " + em);
		});
		
		
//		data.forEach((dpt,emps)->{
//			System.out.println(dpt + " => " + emps);
//		});
		
	}
}
