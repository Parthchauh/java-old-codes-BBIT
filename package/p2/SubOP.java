package p2;
import p1.Same;
class SubOP extends Same
{
    public void disp()
    {
        System.out.println("SubOP disp method");
        System.out.println("SubOP - public variable A=" + a);
        //System.out.println("SubOP - private variable B=" + b);
        //System.out.println("SubOP - default variable c=" + c);
        System.out.println("SubOP - protected variable d=" + d);
    }
}