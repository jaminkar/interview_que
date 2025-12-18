package Interfaces;

public class Constructor {

	public Constructor()
	{
		System.out.println("Inside the constructor");
	}
	
	public Constructor(int a, int b)
	{
		System.out.println("Inside the parameterized constructor");
	}
	
	public Constructor(String str)
	{
		System.out.println(str);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Constructor cd=new Constructor();
		Constructor cdp=new Constructor(4,5);
		Constructor cds=new Constructor("Hey");
		

	}

}
