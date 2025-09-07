class Shape
{
	double d1,d2;
	Shape()
	{
		d1=-1;
		d2=-1;
	}
	Shape(int a,int b)
	{
		d1=a;
		d2=b;
	}
	double getarea()
	{
		return -1;
	}
}
class Rectangle extends Shape
{
	Rectangle(int a,int b)
	{
		super(a,b);
	}
	double getarea()
	{
		return d1*d2;
	}

}
class Triangle extends Shape
{
	Triangle(int a,int b)
	{
		super(a,b);
	}
	double getarea()
	{
		return d1*d2/2;
	}
}
class ShapeDemo
{
	public static void main(String []args)
	{
		Shape s=new Shape(10,20);	
		System.out.println("Area="+s.getarea());

		Rectangle r=new Rectangle(10,20);
		System.out.println("Area of rectangle="+r.getarea());
		
		Triangle t=new Triangle(10,20);
		System.out.println("Area of triangle="+t.getarea());
		
		Shape ref;
		
		ref=s;
		System.out.println(ref.getarea());

		ref=r;
		System.out.println(ref.getarea());
		
		ref=t;
		System.out.println(ref.getarea());
	}
}
	

