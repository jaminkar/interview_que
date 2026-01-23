package interview_questions;

import org.testng.annotations.Test;

public class palindrom {

	@Test()
	public void palindrom1()
	{
		
	String string1 = "ablba1";
	String string2 = "";
	
	for(int i= string1.length() - 1; i>=0; i--)
	{
		string2 = string2 + string1.charAt(i);
	}
	
	if(string1.equals(string2))
	{
	System.out.println("Given String is palindrom");
	}
	else
	{
	System.out.println("Given String is not a palindrom");
	}
	
	}
	
	@Test()
	public void palindrome2()
	{
		String string1 = "ablba";
		StringBuffer sb = new StringBuffer(string1);
		String result = sb.reverse().toString();
		
		if(string1.equals(result))
		{
		System.out.println("Given String is palindrom");
		}
		else
		{
		System.out.println("Given String is not a palindrom");
		}
		
		}
		
	}

