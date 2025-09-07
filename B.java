class A
{
	final void Sum(int a,int b)
	{
		System.out.println("value of A="+a);
		System.out.println("value of B="+b);
		System.out.println("Sum of a + b="+(a+b));
	}
}
class B extends A
{
	public static void main(String args[])
	{
		A ob=new A();
		ob.Sum(10,20);
	}
}