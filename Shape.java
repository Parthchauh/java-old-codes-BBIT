class Shapedemo
{
    float area(float radius)
    {
        return 3.14f * radius * radius;
    }
    float area(float length,float width)
    {
        return length*width;
    }
}
class Shape
{
    public static void main(String []args)
    {
        Shapedemo ob=new Shapedemo();
        float area=ob.area(10);
        System.out.println("area of circle is="+area);
        float area1=ob.area(10,20);
        System.out.println("area of rectangle is="+area1);
    }
}