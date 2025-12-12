package h1;

public class Bruch 
{

	public int zaehler;
	public int nenner;
	
	 Bruch(int zaehler, int nenner)
	 {
		 this.zaehler= zaehler;
		 this.nenner=nenner;
	 }
	 
	 private int ggT(int x, int y) 
	{
		 x = Math.abs(x);
		 y = Math.abs(y);
		 
		 while (y != 0) 
		 {
			 int rest = x % y;
			 x = y;
			 y = rest;
		 }
		    return x;
	}
	 
	 
	 public void shorten()
	 {
		 int teiler = ggT(zaehler,nenner);
		 zaehler = zaehler/teiler;
		 nenner = nenner/teiler;
	 }
	 
	 
	 public boolean hasSameValueAs(Bruch b)
	 {
		 shorten();
		 b.shorten();
		 if(this.zaehler==b.zaehler&& this.nenner==b.nenner)
		 {
			 return true;
		 }
		 else
		 {
			 return false;
		 }
	 }
	
}
