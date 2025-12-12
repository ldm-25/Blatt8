package h2;

public class Node 
{
	int value;
	Node next;
	
	Node(int value)
	{
		this.value=value;
		next = null;
	}
	
	// ka ob erlaubt
	
	public void nex (Node m)
	{
		next = m;
	}
	
	
	public Node gibnext()
	{
		return next;
	}
	
	public int gibv()
	{
		return value;
	}
	
}
