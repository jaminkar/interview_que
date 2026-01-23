package interview_questions;

public class Armstrong {
						
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 371; //153
		int actualnum = num;
		double result = 0;

		while (actualnum != 0) {
		int n = actualnum % 10;
		result = result + Math.pow(n, 3);
		actualnum = actualnum / 10;
		}

		if (result == num) {
		System.out.println(num + " is an Armstrong number");
		} else {
		System.out.println(num + " is not an Armstrong number");
		}
	}
	
	{
		int num = 154;
		int actualnum= num;
		double result = 0;
		
		while(actualnum !=0)
		{
			int n =actualnum%10;
			result = result + Math.pow(n, 3);
			actualnum= actualnum/10;
		}
		
		if(result==num)
		{
			System.out.println(num + "is an ArmStrong number");
		}
		else
		{
			System.out.println(num + "is not an ArmStrong number");
		}
	}
			
}
