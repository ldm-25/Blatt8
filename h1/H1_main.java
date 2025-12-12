package h1;

public class H1_main 
{

	
	public static void main(String args [])
	{
		Bruch b = new Bruch(0,9);
		Bruch a = new Bruch(0,5);
		b.shorten();
		System.out.println("zaehler: "+b.zaehler);
		System.out.println("nenner: "+b.nenner);
		System.out.println(b.hasSameValueAs(a));
	}
	
	
}
