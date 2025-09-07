class Rectangle
{
    int length;
    int width;
    void setdata(int length,int width)
    {
        this.length=length;
        this.width=width;
    }

    void DisplayData()
    {
        System.out.println("length is="+length);
        System.out.println("width is="+width);
    }
}

class RectangleMain{
public static void main(String[] args) {
    Rectangle ob=new Rectangle();
    ob.setdata(10,20);
    ob.DisplayData();

    Rectangle ob2=new Rectangle();
    ob2.setdata(10,20);
    ob2.DisplayData();
}
}