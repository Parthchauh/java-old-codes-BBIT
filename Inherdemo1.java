class A
{
    int a;
}
class B extends A
{
    int b;
}
class C extends B
{
    int c;
    C(int a,int b,int c)
    { 
	super.a=a;
	super.b=b;
        this.c=c;
    }
    public void disp()
    {
        System.out.println("value of A="+super.a);
        System.out.println("value of b="+super.b);
        System.out.println("value of c="+c);
    }
}
class Inherdemo1
{
    public static void main(String[] args)
    {

        C ob=new C(10,20,30);
        ob.disp();
    }
}
