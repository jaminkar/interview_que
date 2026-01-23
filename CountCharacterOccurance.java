package interview_questions;

import org.testng.annotations.Test;

public class CountCharacterOccurance {

	@Test(priority=0)
	public void countChar()
	{
		String str = "apple ball cat dog elephent frog goat hen intelegent";
		
		int result = str.length()-str.replaceAll("a", "").length();
	
		System.out.println(result);
	}
	
	@Test(priority=1)
	public void charcount()
	{
		String str1 = "Workhard and concentrate on your goal";
		int result = str1.length()- str1.replaceAll("o", "").length();
		System.out.println(result);
	}
	
	@Test()
	public void check01()
	{
		String input = "apple ball cat dog elephent frog goat hen intelegent";
		int result = input.length()-input.replaceAll("t", "").length();
		System.out.println(result);
	}
	
	
}
