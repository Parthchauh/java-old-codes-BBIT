class AreaDemo
{
    int length;
    int width; 
    AreaDemo(int length, int width)
    {
        this.length=length;
        this.width=width;
    }
    AreaDemo(AreaDemo ob)
    {
        this.length=ob.length;
        this.width=ob.width;
    }
    void display()
    {
        System.out.println("area of rectangle="+length*width);
    }
}
class Area
{
    public static void main(String[] args) 
    {
        AreaDemo ob=new AreaDemo(10,20);
        ob.display();
        AreaDemo ob2=new AreaDemo(ob);
        ob2.display();
    }
}