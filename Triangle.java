abstract class Shape
{
	double d1,d2;
	Shape(double d1,double d2)
	{
		this.d1=d1;
		this.d2=d2;
	}
	abstract double getarea();
}
class Rectangle extends Shape
{
	Rectangle(double d1,double d2)
	{
		this.d1=d1;
		this.d2=d2;
	}
	double getarea()
	{
		return d1*d2;
	}

}
class Triangle extends Shape
{
	Triangle(double d1,double d2)
	{
		this.d1=d1;
		this.d2=d2;
	}
	double getarea()
	{
		return d1*d2/2;
	}
}

Shape ref;

ref=new Rectangle(10,20);
System.out.println("A:"+ref.getarea());

ref=new Triangle(10,20);
System.out.println("B:"+ref.getarea());
	

