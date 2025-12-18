package Interfaces;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class hashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			
		HashMap<Integer,String> hm=new HashMap<Integer,String>();
		hm.put(0, "First");
		hm.put(1, "Second");
		hm.put(2, "Third");
		hm.put(3, "Fourth");
		System.out.println(hm.get(2));
		//hm.remove(2);
		Set sn=hm.entrySet();
		System.out.println(sn);
		
		Iterator it =sn.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
			Map.Entry mp=(Map.Entry)it.next();
			System.out.println(mp.getKey());
			System.out.println(mp.getValue());
			
		}
		
		
	}

}
