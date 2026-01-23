package interview_questions;

import java.util.Arrays;

import org.testng.annotations.Test;

public class Anagram {
	
	@Test()
	public void checkAnagram()
	{
		String str1 = "Arm1y";
		String str2 = "mary";
		
		char[] array1 = str1.toLowerCase().toCharArray();
		char[] array2 = str2.toLowerCase().toCharArray();
		
		Arrays.sort(array1);
		Arrays.sort(array2);
		if(Arrays.equals(array1, array2))
		{
			System.out.println("The given 2 strings are an Aragram");
		}
		else
		{
			System.out.println("The given 2 strings are not an Aragram");
		}
	}

}
