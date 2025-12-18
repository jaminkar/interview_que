package Interfaces;

import java.util.HashSet;
import java.util.Iterator;

public class hashSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<String> hs = new HashSet<String>();
		hs.add("apple");
		hs.add("banana");
		hs.add("chiku");
		hs.add("orange");
		hs.add("pineapple");
		hs.add("guava");
		System.out.println(hs);
		System.out.println(hs.size());
		System.out.println(hs.isEmpty());
		
		
		//InterView Question
		Iterator<String> i =hs.iterator();
		
	while(i.hasNext())
	{
		System.out.println(i.next());
	}
		
		
	}

}
