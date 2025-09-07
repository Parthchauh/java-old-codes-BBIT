package p1;

class SubSP extends Same
{
    public void disp()
    {
        System.out.println("SubSP disp method");
        System.out.println("SubSP - public variable A=" + a);
        //System.out.println("SubSP - private variable B=" + b);
        System.out.println("SubSP - default variable c=" + c);
        System.out.println("SubSP - protected variable d=" + d);
    }
}