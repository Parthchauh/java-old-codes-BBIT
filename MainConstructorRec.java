class ConstructorRec 
{
    int length;
    int width;

    //without para
    ConstructorRec()
    {
        System.out.println("without parameter");
    }
    
    ConstructorRec(int length , int width)
    {
        this.length=length;
        this.width=width;
    }
    void Display()
    {
    System.out.println("lenght="+length);
    System.out.println("width="+width);
    }
}
    class MainConstructorRec {
    public static void main(String[] args) {
        /*ConstructorRec ob=new ConstructorRec();
        ob.Display();*/

        ConstructorRec ob1=new ConstructorRec(10,20);
        ob1.Display();
    }
}