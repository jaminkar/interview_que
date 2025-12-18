package Interfaces;

public class Childclass extends Parentclass {

	String name=("Child Name");
	
	public void getstringdata() {
		
		System.out.println(name);//local name will be printed
		System.out.println(super.name);//parent class name will be printed
	}
	
	public void getdata()
	{
		System.out.println("Get Data from Child class");//local name will be printed
		super.getdata();
	}
	public Childclass() 
	{
		super();
		System.out.println("Child Class Constructor");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Childclass cs=new Childclass();
		
		cs.getstringdata();
		cs.getdata();
		
		
	}

}
