package interview_questions;

import org.testng.annotations.Test;

public class Reverse_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		@Test()
		public void reverse()
		{
		String inputString = "Level";
		String outputString = "";

		/*
		* Writing a for loop and looping in the reverse order to get the reverse String
		* as output.
		*/

		for (int i = inputString.length() - 1; i >= 0; i--) 
		{
			outputString = outputString + inputString.charAt(i);
		}

		System.out.println(outputString);
		}
	}
	
		@Test()
		public void ByStringBuffer()
		{
			String input = "jaminkar";
			StringBuffer sb = new StringBuffer(input);
			String result = sb.reverse().toString();
			System.out.println(result);
			
		}
		
		@Test()
		public void ByStringBuffer01()
		{
			String input = "Heeresh";
			StringBuffer sb1 = new StringBuffer(input);
			String result01 = sb1.reverse().toString();
			System.out.println(result01);
			
			
		}
	
	
	
	
	
	
}
