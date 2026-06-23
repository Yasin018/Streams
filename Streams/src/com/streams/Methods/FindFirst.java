package com.streams.Methods;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

public class FindFirst {
	public static void main(String[] args) {
		ArrayList<String> nums1 = new ArrayList<String>(Arrays.asList("1","2","3"));
		ArrayList<String> ladiesDresses = new ArrayList<String>() {
			{
				add("Lehanga");
				add("Patiyala");
				add("Chudidar");
				add("Kurti");
				add("Jeans");
				add("Kurti Sets");
			}
		};
		
		//System.out.println(ladiesDresses.stream().filter((x) -> x.startsWith("K")).findFirst());
		//findFirst returns optional
		//Optional<String> optstr = ladiesDresses.stream().filter((x) -> x.startsWith("K")).findFirst();
		
		Optional<String> optstr = ladiesDresses.stream().filter((x) -> x.startsWith("m")).findFirst();
		//System.out.println(optstr.get()); //it throws NoSuchElementException when no value returns
		
		//using OrElse
		String dress =ladiesDresses.stream().filter((x) -> x.contains("ur"))
				.findFirst().orElse("No Such Elements Found");
		System.out.println(dress);
		
		//using OrElseGet
		//It takes a supplier function with No Parameter, usually some db functions will use here
		String jeans =ladiesDresses.stream().filter((x) -> x.contains("ns"))
				.findFirst().orElseGet(()->"Unknown");
		System.out.println(jeans);
	}
}
