class A
{
    void display()
    {
        System.out.println("class A");
    }
}
class B extends A
{
    void display()
    {
        System.out.println("class B");
    }
}
class C extends A
{
    void display()
    {
        System.out.println("class C");
    }
}
class H
{
    public static void main(String[] args)
    {
        A ob= new A();
        ob.display();
        B obj = new B();
        obj.display();
        C obj1 = new C();
        obj1.display();
    }
}