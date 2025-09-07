package mypackage;

class Rectangle
{
    int l,b;
    Rectangle(int l,int b)
    {
        this.l=l;
        this.b=b;
    }
    void disp()
    {
        System.out.println("length="+this.l);
        System.out.println("breadth="+this.b);
    }
}