package com.streams;

public class Employee {

	private String EmpName;
	private double salary;
	private String city;
	
	public Employee(String EmpName, double salary, String city) {
		super();
		this.EmpName = EmpName;
		this.salary = salary;
		this.city = city;
	}

	public Employee() {
		// TODO Auto-generated constructor stub
		super();
	}

	@Override
	public String toString() {
		return "Employee [EmpName=" + EmpName + ", salary=" + salary + ", city=" + city + "]";
	}

	public String getEmpName() {
		return EmpName;
	}

	public void setEmpName(String empName) {
		EmpName = empName;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}
}
