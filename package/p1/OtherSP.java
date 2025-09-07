package p1;

class OtherSP
{
    public static void main(String[] args)
    {
        Same ob=new Same();
        ob.disp();

        SubSP sp=new SubSP();
        sp.disp();

        System.out.println("From other class smame package.");
        System.out.println("OtherSP - public variable A=" + ob.a);
        //System.out.println("OtherSP - private variable B=" + ob.b);
        System.out.println("OtherSP - default variable c=" + ob.c);
        System.out.println("OtherSP - protected variable d=" + ob.d);
    }
}