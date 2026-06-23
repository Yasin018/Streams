package com.streams.MethodReferences;

public class MethodRef {
	public static void main(String[] args) {
		//instead of using lamda expressions or anonumous inner class to implement calculate
		//we have used another static method, which is having similar functionality from a different class
		
		//reference to static method
		Calculator calc = MathUtil::findSum;
		calc.calculate(32, 459);
		
		//reference to non-static (instance) method
		Calculator calcProduct = new MathUtil()::findProduct;
		calcProduct.calculate(32, 45);
	}
}
