package interview_questions;

import java.util.HashMap;

import org.testng.annotations.Test;

public class printrepeatedchar {

	@Test()
	public void repeatChar()
	{
		String s = "elephant";
		int count = 1;
		char[] array = s.toCharArray();
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();
		
		for(int i=0; i<s.length()-1; i++)
		{
			if(!map.containsKey(array[i]))
			{
				map.put(array[i], count);
			}
			else
			{
				map.put(array[i], map.get(array[i])+1);
			}
		}
		for(Character m: map.keySet())
		{
			if(map.get(m)>1)
			{
			System.out.println("The count of the character "  +m+ " is" +map.get(m));
			}
		}
		
	}
	
		@Test()
		public void check03()
		{
			String input = "Happy";
			input = input.replaceAll("^a-zA-Z", "").toLowerCase();
			System.out.println(input);
			char[] array = input.toCharArray();
			HashMap<Character, Integer> map = new HashMap<Character, Integer>();
			int count = 1;
			for(int i=0; i<array.length-1; i++)
			{	
				if(!map.containsKey(array[i]))
				{
					map.put(array[i], count);
				}
				else
				{
					map.put(array[i], map.get(array[i])+1);
				}
			}
			for(char s: map.keySet())
			{
				if(map.get(s)>1)
				{
					System.out.println(s);
				}
			}
			
			
		}
	
}
