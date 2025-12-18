package Interfaces;

public class This {

	int a= 5;
	
	public void getdata() {
		
		int a= 3;
		System.out.println(a);
		System.out.println(this.a);
		int b=a+this.a;
		System.out.println(b);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		This this1=new This();
		this1.getdata();
	}

}
