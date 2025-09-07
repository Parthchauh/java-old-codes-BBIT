class Rec{

    double length,width;
    Rec(int a,int b)
    {
        length=a;
        width=b;
    }
    int area(int length,int width)
    {
        this.length=length;
        this.width=width;
        return length*width;
    }
    double area(double width,double length)
    {
        this.length=length;
        this.width=width;
        return 0.5*length*width;
    }
    
}
public class Main_Overloading {
    public static void main(String[] args) {
        Rec ob=new Rec(10,20);
        double rec=ob.area(10,20);
        double tri=ob.area(10d,20d);
        System.out.println("area of rectangle is="+rec);
        System.out.println("area of triangle is="+tri);
    }
}