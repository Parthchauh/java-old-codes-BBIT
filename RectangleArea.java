class Rectangledemo
{
    int length;
    int width;

    Rectangledemo(int length,int width)
    {
        this.length = length;
        this.width = width;
    }
    Rectangledemo(Rectangledemo ob)
    {
        this.length=ob.length;
        this.width=ob.width;
    }
    void getarea()
    {
        System.out.println("area of rectanle is="+length*width);
    }
}
class RectangleArea
{
    public static void main(String[] args) {
        Rectangledemo ob=new Rectangledemo(10,20);
        Rectangledemo ob1=new Rectangledemo(ob);
        ob.getarea();
        ob1.getarea();
    }
}