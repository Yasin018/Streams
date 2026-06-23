package com.streams.MethodReferences;

public class Employee {

	private String EmpName;
	private double salary;
	
	public Employee(String EmpName, double salary) {
		super();
		this.EmpName = EmpName;
		this.salary = salary;
	}

	public Employee() {
		// TODO Auto-generated constructor stub
		super();
	}

	@Override
	public String toString() {
		return "Employee [EmpName=" + EmpName + ", salary=" + salary +"]";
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
}
