class A
{
    int a;
    A(int a)
    {
        System.out.println("class A costructor called..");
        this.a=a;
    }
}
class B extends A
{
    int b;
    B(int a,int b)
    {
        super(a);
        System.out.println("class B costructor called..");
        this.b=b;
    }
}
class C extends B
{
    int c;
    C(int a,int b,int c)
    { 
        super(a,b);
        System.out.println("class C costructor called..");
        this.c=c;
    }
    public void disp()
    {
        System.out.println("value of A="+a);
        System.out.println("value of b="+b);
        System.out.println("value of c="+c);
    }
}
class Inherdemo
{
    public static void main(String[] args)
    {

        C ob=new C(10,20,30);
        ob.disp();
    }
}
