import  java.util.*;
class A
{
	int a;
	A()
	{
		System.out.println("super class without parameter constructor");
	}
	A(int a)
	{
		System.out.println("super class with parameterized constructor");
		this.a = a;
	}
}
class B extends A
{
	int b,c;
	B(int x,int y,int z)
	{
		System.out.println("sub class parametrized constructor..");
		a=x;
		b=y;
		c=z;
	}
}
class InherCall
{
	public static void main(String []args)
	{
		A ob1=new A(10);
		System.out.println("a="+ob1.a);
		
		B ob=new B(10,20,30);
		System.out.println("a="+ob.a);
		System.out.println("b="+ob.b);
		System.out.println("c="+ob.c);
	}
}