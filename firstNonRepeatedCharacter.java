package interview_questions;

import java.util.HashMap;
import java.util.LinkedHashMap;

import org.testng.annotations.Test;
import java.util.Map.Entry;

public class firstNonRepeatedCharacter {

	@Test()
	public void check()
	{
		String input = "Nothing";
		input =input.toLowerCase();
		System.out.println(input);	
		HashMap<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		int count =1;
		
		for(int i = 0; i<input.length()-1 ; i++)
		{
			if(!map.containsKey(input.charAt(i)))
			{
				map.put(input.charAt(i), count);
			}
			else
			{
				map.put(input.charAt(i), map.get(input.charAt(i))+1);
			}
		}
		
		for(Entry<Character, Integer> entry:map.entrySet())
		{
			if(entry.getValue()==1)
			{
				System.out.println("The first non repeated char is :" +entry.getKey());
				break;
			}
			
		}
	}
	
}
