package com.streams.first;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Java","Javascript","React","Devops");
		
		list.stream().filter(x -> x.contains("a")).sorted()
		.forEach(System.out::println);
		
		List<String> techs = list.stream().sorted()
				.limit(3).collect(Collectors.toList());
		for(String x: techs) {
			System.out.println("X:"+x);
		}
		
		System.out.println(">>>");
		String[] name = {"me","you","they","them"};
		Stream.of(name).skip(2).forEach(System.out::println);
		
		System.out.println(">>>");
		//indexing using streams
		Arrays.stream(name,1,4).forEach(System.out::println);
	}
}
