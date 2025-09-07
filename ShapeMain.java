class Shape
{
	double length width;
	int area(int length,int width)
	{
		this.length=length;
		this.width=width;
		return length*width;
	}
	double area(double length,double width)
	{
		this.length=length;
		this.width=width;
		return 0.5*length*width;
	}
}
class ShapeMain
{
	public static void main(String []args)
	{
		Shape ob=new Shape();
		double rec=ob.area(10,20);
		double tri=ob.area(10d,20d);
		System.out.println("area of rectangle is="+rec);
		System.out.println("area of triangle is="+tri);
	}
}