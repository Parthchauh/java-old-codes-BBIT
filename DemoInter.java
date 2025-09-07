interface A
{
	int x=010;
	public abstract void disp();	
};

class Aclass implements A
{
	public void disp()
	{
		System.out.println("value of X="+x);
	}
}

class DemoInter
{
	public static void main(String []args)
	{
		Aclass ob=new Aclass();
		ob.disp();	
	}
}