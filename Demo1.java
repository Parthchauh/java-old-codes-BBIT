interface A
{
	default void disp()
	{
		System.out.println("interface A default method called");
	}
}
interface B extends A
{
	default void disp()
	{
		System.out.println("interface B default method called");
	}
}
class C implements B
{
	/*public void disp()
	{
		System.out.println("class C implements A");
	}*/
}
class Demo1
{
	public static void main(String[] args)
	{
		C ob=new C();
		ob.disp();
	}
}
	