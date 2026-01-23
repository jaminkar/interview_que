package interview_questions;

import org.testng.annotations.Test;

public class Reverse_every_word {

	@Test()
	public void reverse_word()
	{
		String str = "The java learning";
		str = str.replaceAll("^a-zA-Z ", " ").toLowerCase();
		System.out.println(str);
		
		String[] array = str.split(" ");
		
		for(String s:array)
		{
			System.out.println(s);
			StringBuffer sb = new StringBuffer(s);
			sb = sb.reverse();
			System.out.println(sb);
		}
	}
	
	@Test()
	public void reverse_word01()
	{
		String str = "The java learning";
		str = str.replaceAll("^a-zA-Z ", " ").toLowerCase();
		System.out.println(str);
		String reverse_result = "";
		String[] arr = str.split(" ");
		
		for(String a:arr)
		{	
			String reverse = "";
			System.out.println(a);
			int j = a.length()-1;
			System.out.println("j="+j);
			
			while(j>=0)
			{
				char ch = a.charAt(j);
				reverse = reverse + ch;
				j--;
			}
			reverse_result = reverse_result + reverse +" ";	
		}
		System.out.println(reverse_result);
	}
	
}
