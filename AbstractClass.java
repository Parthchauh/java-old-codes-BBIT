abstract class Shape
{
	double d1,d2;
	Shape(double d1,double d2)
	{
		this.d1=d1;
		this.d2=d2;
	}
	abstract double getArea();
}
class Rectangle extends Shape
{
	Rectangle(double d1,double d2)
	{
		super(d1,d2);
	}
	double getArea()
	{
		return d1*d2;
	}
}
class Triangle extends Shape
{
	Triangle(double d1,double d2)
	{
		super(d1,d2);
	}
	double getArea()
	{
		return 0.5*d1*d2;
	}
}
class AbstractClass
{
	public static void main(String []args)
	{

	Shape ref;
	ref=new Rectangle(10,20);
	System.out.println("A:"+ref.getArea());
	
	ref=new Triangle(20,30);
	System.out.println("A:"+ref.getArea());
	}
}
	