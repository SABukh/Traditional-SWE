	
package com.traditional.calculator;

public class Calculator {

    private int a;
    private int b;





	public Calculator(int a, int b) {
		// TODO Auto-generated constructor stub
		this.a = a;
        this.b = b;
	}



	public int add() {
        return a + b;
    }

    public int subtract() {
        return a - b;
    }

    public int multiply() {
        return a * b;
    }

    public double divide() {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return (double) a / b;
    }
}
