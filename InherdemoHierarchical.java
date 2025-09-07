class A
{
    int a,b,c;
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
class C extends A
{
    int c;
    C(int a,int c)
    { 
        super(a,c);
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
class InherdemoHierarchical
{
    public static void main(String[] args)
    {

        C ob=new C(10,20,30);
        ob.disp();
    }
}
