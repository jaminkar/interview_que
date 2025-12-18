package Interfaces;

public class Exceptions {

	
	static int b=7;
	static int c=0;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try
		{
			int k=b/c;
			//int arr[]= new int[5];
			//System.out.println(arr[7]);
			System.out.println(k);
		}
		catch(ArithmeticException at)
		{
			System.out.println("I caught an Arithmatic Exception");
		}
		
		//catch(IndexOutOfBoundsException iobe)
		//{
			//System.out.println("I caught an Indexbound exception");
		//}
		catch(Exception e)
		{
			System.out.println("I cought an exception");
		}
		
		finally
		{
			System.out.println("We are in Finally block");
		}

	}

}
