class Counter
{
	static int count=0;
	int x;

	Counter(int a)
	{
		count++;
		x=a;
	}
}

class MainCounter
{
	public static void main(String []a)
	{
		Counter ob=new Counter(10);
		System.out.println("Total object="+ob.count);
		System.out.println("value of that object is="+ob.x);
		Counter ob2=new Counter(20);
		System.out.println("Total object="+ob2.count);
		System.out.println("value of that object is="+ob2.x);
	}
}