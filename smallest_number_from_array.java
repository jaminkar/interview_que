package Interfaces;

public class smallest_number_from_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        //int a[][] = new int[3][3];
		/*a[0][0]=112;
		a[0][1]=100;
		a[0][2]=322;
		a[1][0]=344;
		a[1][1]=544;
		a[1][2]=644;
		a[2][0]=70;
		a[2][1]=88;
		a[2][2]=900;*/
		
		
		int a[][]={{112,100,322},{44,544,644},{70,88,900}};
		
		int s=a[0][0];
		
		for(int i = 0;i<3;i++)
		{	
			for(int j=0;j<3;j++)
			{
				
				{
					if(a[i][j]<s)
					{
					s=a[i][j];
					}

				}
				
		
			}
		}
		System.out.println(s);
}
}
