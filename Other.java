final class A
{
		int a=10;
}
class B extends A
{
	public static void main(String args[])
	{
		System.out.println("the value of a="+a);
	}
}

class Other
{
	B obj=new B();
}