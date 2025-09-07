package p1;

public class Same
{
    public int a=10;
    private int b=20;
    int c=30;
    protected int d=40;

    public void disp()
    {
        System.out.println("Same Disp Method");
        System.out.println("public variable A=" + a);
        System.out.println("private variable B=" + b);
        System.out.println("default variable c=" + c);
        System.out.println("protected variable d=" + d);
    }
}