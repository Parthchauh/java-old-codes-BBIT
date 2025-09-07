class Test 
{
    int x;
    void setdata(int x)
    {
        this.x=x;
    }
    void display()
    {
        System.out.println("x= "+x);
    }
    
}

class ThisDemo
{
    public static void main(String []args) 
    {
        Test ob=new Test();
        ob.setdata(10);
        ob.display();

        Test ob2=new Test();
        ob.setdata(100);
        ob.display();
    }
}
