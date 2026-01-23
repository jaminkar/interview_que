package interview_questions;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.testng.annotations.Test;

public class largestWord {

	@Test()
	public void largestWord1()
	{
	String str = "the situiation is very delicate while persuing new skills";
	String largestW = "";
	String[] arr = str.split(" ");
	for(String word: arr)
	{
		if(largestW.length()<arr.length)
		{
			largestW= word;
		}
		
	}
	System.out.println(largestW);
	}
	
	@Test()
	public void lString()
	{
		String string = "bbbb";
		 int start=0,end=0,max_length=0;
	       Set<Character> set= new HashSet<>();
	       while(end<string.length()){
	        if(!set.contains(string.charAt(end))){
	          set.add(string.charAt(end));
	            end++;
	            max_length=Math.max(max_length,end-start);
	        }else{
	            set.remove(Character.valueOf(string.charAt(start)));
	            start++;
	        }
	        
	       }
	       System.out.println(max_length);
}
	
	@Test()
	public void lString01()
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