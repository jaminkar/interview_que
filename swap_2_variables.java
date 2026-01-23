package interview_questions;

public class swap_2_variables {

public static void main(String[]args){
	String A = "Heeresh";
	
	String B = "Jaminkar";
	
	A =  A + B; //combine 2 String A= HeereshJaminkar; A = 6+4
	System.out.println(A);
	B= A.substring(0, A.length()-B.length()); //b = a-b = 10-4 = 6
	A= A.substring(B.length());               //a = a-b = 10-6 = 4

	System.out.println("A = " + A);
	System.out.println("B = " + B);
}
}
