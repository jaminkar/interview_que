package Interfaces;

import java.util.ArrayList;

public class ArrayListExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> a =new ArrayList<String>();
		a.add("Heeresh");
		a.add("Tester");
		a.add("Quinn                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  ox");
		System.out.println(a);
		a.add(0, "Jaminkar");
		System.out.println(a);
		//a.remove(1);
		//System.out.println(a);
		a.get(2);
		System.out.println(a.get(2));
		a.contains("Testing");
		System.out.println(a.contains("Tester"));
		System.out.println(a.indexOf("Tester"));
		System.out.println(a.isEmpty());
		System.out.println(a.size());
		System.out.println(a.iterator());
		
		
	}

}
