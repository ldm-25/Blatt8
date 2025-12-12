package h2;

public class SimpleList 
{

	Node head;
	
	public SimpleList()
	{
		head = new Node(Integer.MIN_VALUE);
		head.next = null;
	}
	
	public Node getFirst()
	{
		
		
		return head.gibnext();
	}
	
	public Node getLast()
	{
		Node l;
		l = head;
		while (l.gibnext()!=null)
		{
			l=l.gibnext();
		}
		return l;
	}
	
	
	public void append(int newValue)
	{
		Node neu;
		neu= new Node(newValue);
		getLast().nex(neu);
	}
	
	
	public Node findFirst(int value)
	{
		Node l;
		l = head;
		while (l!=null)
		{
			if(l.gibv()==value)
			{
				return l;
			}
			else
			{
			l=l.gibnext();
			}
		}
		return null;
		
	}
	
	
	public boolean insertAfter(int preValue, int newValue)
	{
		Node l;
		l = head;
		while (l!=null)
		{
			if(l.gibv()==preValue)
			{
				Node n;
				n = new Node(newValue);
				n.nex(l.gibnext());
				l.nex(n);
				
				return true;
			}
			else
			{
			l=l.gibnext();
			}
		}
		return false;
	}
	
	public boolean delete(int value)
	{
		Node l, m;
		l = head.gibnext();
		m = head;
		while (l!=null)
		{
			if(l.gibv()==value)
			{
				
					m.nex(l.gibnext());
					return true;
			}
			else
			{
				
			m = l;
			l=l.gibnext();
			
			}
		}
		return false;
		
	}
	
	
	public void ausgabe()
	{
		Node l;
		l = head.gibnext();
		while (l!=null)
		{
			System.out.println(l.gibv());
			l=l.gibnext();
		}
	}
	
}
