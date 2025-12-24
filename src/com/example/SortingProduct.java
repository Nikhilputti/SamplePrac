package com.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SortingProduct {
	
	public static void main(String[] args) {
		
		
		List<Product> products = Arrays.asList(new Product(300,"soap"), new Product(350, "tub"), new Product(320,"paste"));
		
		List<Product> por = products.stream().sorted(Comparator.comparingDouble(Product::getPrice).reversed()).collect(Collectors.toList());
		
		System.out.println(por);
		
		
		Optional<Product> pro = products.stream().max(Comparator.comparingDouble(Product::getPrice));
		
		System.out.println(pro.get());
	}

}
