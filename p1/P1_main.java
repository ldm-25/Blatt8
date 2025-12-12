package p1;

public class P1_main 
{
	public static void main (String args [])
	{
		getNumber(82);
	}
	
	public static int getNumber (int a)
	{
		int n = a >= 42 ? 42:0;
		System.out.print(n);
		return n;
		
	
	}
}
