package com.streams.MethodReferences;

import java.util.Arrays;

class user{
	String name;
	
	public user(String name){
		super();
		this.name = name;
	}
	public void print() {
		System.out.println(name);
	}
}
public class MethodRefArbitaryType {
	public static void main(String[] args) {
		
		//reference to instance method
		//of an arbitrary object of a particular type
		
		//instance method over here is print()
		//Type over here is user
		Arrays.asList(new user("Person 1"), new user("Person 2"))
		.stream().forEach((user)->user.print());
		
		Arrays.asList(new user("Person 1"), new user("Person 2"))
		.stream().forEach(user::print);
		
		//Arrays.asList("HTML","CSS","JAVA","Spring")
		//.stream().map(x-> x.toLowerCase()).forEach(System.out::println);
		
		Arrays.asList("HTML","CSS","JAVA","Spring")
		.stream().map(String::toLowerCase).forEach(System.out::println);
	}
}
