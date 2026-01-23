package interview_questions;

import org.testng.annotations.Test;

public class SubString {

	
	@Test()
	public void seprateString()
	{
		String str = "www.facebook.com";
		
		String first4 = str.substring(0,4);
		System.out.println(first4);
		
		String last4 = str.substring(str.length()-4, str.length());
		System.out.println(last4);
		
		String url = str.substring(4, str.length()-4);	
		System.out.println(url);
	}
}
