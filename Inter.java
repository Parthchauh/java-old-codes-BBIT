interface I
{
	abstract void disp();
}

interface Demo extends I
{
	void Disp1();
}

class B implements Demo
{
	public void disp()
	{
		System.out.println("Hello Java form disp()");
	}
	/*public void Disp1()
	{
		System.out.println("Hello Java form Disp1()");	
	}*/
}

class Inter
{
	public static void main(String []args)
	{
		B ob=new B();
		ob.disp();
		//ob.Disp1();
	}
} 