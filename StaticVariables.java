package Interfaces;

public class StaticVariables {

			String name;   //Instance variable
			String address;
			static String city = "Nagpur"; //Class Variable "all static variables are class variables
			static int i=0;
			
			
			StaticVariables(String name, String address)//local variables
			{
				this.name = name;
				this.address = address;
				i++;
				System.out.println(i);
				
			}
			static  //Static block we can  initilize value here also instead of line by line 
			{
				//city ="Nagpur";
				//i=0;
				
			}
			
			public void getAddress()
			{
				System.out.println(address+" "+city);
			
			}
			
			public static void getCity()
			{
				System.out.println(city);                                                                                                                                                                                         
				
			}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StaticVariables obj = new StaticVariables("Heeresh", "DP Road");
		StaticVariables obj1 = new StaticVariables("Nishant", "Haizipahad");
		StaticVariables obj2 = new StaticVariables("Sanket", "Manish Nagar");
		obj.getAddress();
		obj1.getAddress();
		obj2.getAddress();
		StaticVariables.getCity();//Static methods can be called with the help of class name only. and its not object dependent.
		
		

	}
}
