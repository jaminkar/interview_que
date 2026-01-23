package interview_questions;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

public class LongestString {

	@Test()
	public void lString()
	{
	String s="abcabcbb";
	int start=0;
	int end=0;
	int max_length=0;
	
	List<Character> list = new ArrayList<Character>();
		
	while(end<s.length())
	{
		if(!list.contains(s.charAt(end)))
		{
			list.add(s.charAt(end));
			end++;
			max_length = Math.max(max_length, list.size());
		}
		else
		{
			list.remove(Character.valueOf(s.charAt(start)));
		}
	}
	
	System.out.println(max_length);
	}
}
