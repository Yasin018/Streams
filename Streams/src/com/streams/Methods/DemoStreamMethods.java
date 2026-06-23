package com.streams.Methods;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.streams.Employee;

public class DemoStreamMethods {
	public static void main (String[] args) {
		List<Employee> employees = Arrays.asList(new Employee("Yasin",125000.0,"Hyderabad"),
				new Employee("Nandini",35000.0,"Ikkade"),
				new Employee("karimulla",45000.0,"Hyderabad"));
		
		Employee streamEmp = employees.stream().filter((x)-> x.getCity().equals("Ikk"))
				.findFirst()
				//.orElse(new Employee());
				//.orElseGet(() -> new Employee("bhAAii",30099.9,"Hyd"));
				.orElseThrow(() -> new RuntimeException("No Such Value Found"));
				//.get();
		System.out.println(streamEmp);
	}
}
