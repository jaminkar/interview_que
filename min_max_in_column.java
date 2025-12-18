package Interfaces;

public class min_max_in_column {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]={{112,100,322},{544,44,644},{70,88,900}};
		
		int s=a[0][0];
		int max=a[0][0];
		int c=0;
		int l=0;
		
		for(int i = 0;i<3;i++)
		{	
			for(int j=0;j<3;j++)
			{
				
				{
					if(a[i][j]<s)
					{
					s=a[i][j];
					c=j;
								
					}
					
				}
				}
				}
		System.out.println(c);	
		System.out.println(s);
		for(int i=0;i<3;i++)
		{
			if(a[i][c]<s)
			{
				System.out.println(a[i][c]);
				max=a[i][c];
				
			}
		}	
		//lSystem.out.println(max);
		
	}
	}

