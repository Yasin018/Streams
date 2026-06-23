package com.streams.MethodReferences;

interface ShapeFactory {
	Shape getShape(int x);
}

class Shape {
	int x;
	public Shape(int x) {
		super();
		this.x = x;
	}
	
	void area() {
		System.out.println("Area: "+ x*x);
	}
}
public class MethodRefConstuctor {
	public static void main(String[] args) {
		//using lamba expression 
		//ShapeFactory factory = (x)-> {
		//	return new Shape(x);
		//};
		
		//reference to constructor
		ShapeFactory factory = Shape::new;
		
		Shape shape = factory.getShape(20);
		shape.area();
	}
}
