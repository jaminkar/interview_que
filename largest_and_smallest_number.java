package interview_questions;

import java.util.Arrays;

import org.testng.annotations.Test;

import io.reactivex.rxjava3.internal.operators.single.SingleFromUnsafeSource;

public class largest_and_smallest_number {
	
	@Test()
	public void LargestandSmallest()
	{
		int array[]= {10,2,4,20,40,19,100};
		int largest = array[0];
		int smallest= array[0];
		
		
		for(int i=1; i<=array.length-1; i++)
		{
			if(array[i]>largest)
			{
				largest=array[i];
			}
			else if(array[i]<smallest)
			{
				smallest= array[i];
			}
		}
		System.out.println(Arrays.toString(array));
		System.out.println(largest);
		System.out.println(smallest);
		
	}

}
