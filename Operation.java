package Interfaces;
import Interfaces.Calculator;
import Interfaces.Read;

public class Operation implements Calculator, Read {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator a = new Operation();
		Read r = new Operation();
		a.add();
		a.subtract();
		a.multiply();
		a.divide();
		r.query();

	}

	@Override
	public void add() {
		// TODO Auto-generated method stub
		System.out.println("Add operation");
		
	}

	@Override
	public void subtract() {
		// TODO Auto-generated method stub
		System.out.println("Subtract operation");
		
	}

	@Override
	public void multiply() {
		// TODO Auto-generated method stub
		System.out.println("Multiply operation");
		
	}

	@Override
	public void divide() {
		// TODO Auto-generated method stub
		System.out.println("Divide operation");
		
	}

	@Override
	public void query() {
		// TODO Auto-generated method stub
		
	}

}
