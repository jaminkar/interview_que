package interview_questions;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

public class word_count {
	
	@Test()
	public void check()
	{
	String inputString = "what is the success we want to achieve in our life to became successful in life";
	
	inputString = inputString.replaceAll("[^a-zA-Z ]", "").toLowerCase();
	Map<String, Integer> map=new HashMap<String, Integer>();
	System.out.println(inputString);
	Integer count = 1;
	String[] array = inputString.split(" ");
	
	for(Integer i = 0; i<array.length; i++)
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
	for(String h: map.keySet())
	{
		if(map.get(h)>1)
		{
		System.out.println("The count of word:" +h+ "=" +map.get(h));
		}
	}
	}
	
	
	@Test()
	public void check2()
	{
		String str= "happy People. live, happy in life in the world";
		str = str.replaceAll("a^zA^Z", " ").toLowerCase();
		System.out.println(str);
		
		String[] array = str.split(" ");
		
		for(String s: array)
		{
			System.out.println(s);
		}
		HashMap<String, Integer> map= new HashMap<String, Integer>();
		int count = 1;
		for(int i=0; i<array.length; i++ )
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
		for(String h: map.keySet())
		{
			if(map.get(h)>1)
			{
				System.out.println( "" +h+ map.get(h));
			}
		}
		
	}
	
	@Test()
	public void check03()
	{
		
		String input = "Hey there we are checking the code we will be working on checking";
		
		input = input.replaceAll("[^a-zA-Z]", "\\ ").toLowerCase();
		System.out.println(input);
		String[] array = input.split(" ");
		
		for(int i=0; i<array.length; i++)
		{
			System.out.println(array[i]);
		}
		
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		int count = 1;
		for(int i=0; i<array.length; i++)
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
		for(String m: map.keySet())
		{
			if(map.get(m)>1)
			{
				System.out.println("The repeat words from given string is " +m);
			}
			
		}
		
		
		
	}
	
	@Test()
	public void Test01()
	{
		String str = "The repeat words is from given string is xyz";
		str = str.replaceAll("^a-zA-Z ", "").toLowerCase();
		System.out.println(str);
		String[] array = str.split(" ");
		
		for(int i=0; i<array.length; i++)
		{
			System.out.println(array[i]);
			
		}
		
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		int count =1;
		for(int i = 0; i<array.length; i++)
		{
			if(!map.containsKey(array[i]))
			{
				map.put(array[i], count);
			}
			else {
				map.put(array[i], map.get(array[i])+1 );
			}
		}
		
		for(String m: map.keySet())
		{
			if(map.get(m)>1)
			{
			System.out.println("The repeat word is: " +m);
			}
			
		}
		
		
	}

}
