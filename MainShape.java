class Shape
{
    double getarea(double Length,double Width)
    {
        double area=Length*Width;
        return area;
    }
    double getarea(double radius)
    {
        double area=radius*radius;
        return area;
    }
}
class MainShape {
    public static void main(String[] args)
    {
        Shape ob=new Shape();
        double area=ob.getarea(10,20);
        double area1=ob.getarea(10);
        System.out.println(area);
        System.out.println(area1);
    }
}
