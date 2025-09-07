class Conover
{

    int Shape(int height,int width)
    {
        return height*width;
    }

    int Shape(int length)
    {
        return length*length;
    }
}
class MainConover
{
    public static void main(String []args)
    {
        Conover ob=new Conover();
        int rec=ob.Shape(10,20);
        int cir=ob.Shape(10);

        System.out.println(rec);
        System.out.println(cir);
    }
}