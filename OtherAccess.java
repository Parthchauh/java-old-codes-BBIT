class AccessA
{
	public int a=10;
	private int b=10;
	int c=20;
	protected int d=10;

	void disp(){
	System.out.println("a="+a);
	System.out.println("b="+b);
	System.out.println("c="+c);
	System.out.println("d="+d);}
}
class AccessB extends AccessA
{
	void disp1()
	{
	System.out.println("a="+a);
	//private cannot be accessed outside the class System.out.println("b="+b);
	System.out.println("c="+c);
	//System.out.println("d="+d);
	}
}
class OtherAccess
{
	public static void main(String []args)
	{
		AccessB ob=new AccessB();
		ob.disp();
		ob.disp1();
	}
}