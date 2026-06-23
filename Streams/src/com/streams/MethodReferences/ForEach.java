package com.streams.MethodReferences;

import java.util.HashMap;
import java.util.Map;

public class ForEach {

	public static void main(String[] args) {

		Map<Integer,String> fruitmap = new HashMap<>(); 
		fruitmap.put(1, "apple");
		fruitmap.put(2, "banana");
		fruitmap.put(3, "custard");
		fruitmap.put(4, "dsdfj");
		
		fruitmap.forEach((key,value)->System.out.println("key: "+key+"  Value: "+value));
		
		//using method reference
		fruitmap.entrySet().forEach(System.out::println);//entryset is method reference example,means using predefined method
		fruitmap.keySet().forEach(System.out::println);
		fruitmap.values().forEach(System.out::println);
		
		HashMap<Integer,Employee> map = new HashMap<>();
		
		map.put(1, new Employee("Person 1",30000.443));
		map.put(2, new Employee("Person 2",50043.443));
		map.put(3, new Employee("Person 3",67000.443));
		map.put(4, new Employee("Person 4",864000.443));
	}

}
