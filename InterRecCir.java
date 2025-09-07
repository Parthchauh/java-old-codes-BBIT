interface Rect
{
	public abstract void getAreaRect(int length,int width);
};

interface Circle extends Rect
{
	public abstract void getAreaCir(int radius);
};

class B implements Circle
{
	public void getAreaRect(int length,int width)
	{
		System.out.println("area of Rectangle is="+length*width);
	}
	public void getAreaCir(int radius)
	{
		System.out.println("area of Circle is="+2*3.14*radius);
	}
	
}

class InterRecCir
{
	public static void main(String []args)
	{
		B ob=new B();
		ob.getAreaRect(10,20);
		ob.getAreaCir(20);
	}
} 