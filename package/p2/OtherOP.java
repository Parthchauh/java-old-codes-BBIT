package p2;
import p1.Same;

class OtherOP
{
    public static void main(String[] args)
    {
        Same ob=new Same();
        ob.disp();

        SubOP op=new SubOP();
        op.disp();

        System.out.println("OtherOP disp method");
        System.out.println("OtherOP - public variable A=" + ob.a);
        //System.out.println("OtherOP - private variable B=" + b);
        //System.out.println("OtherOP - default variable c=" + c);
        //System.out.println("OtherOP - protected variable d=" + d);

    }
}