class MyThread extends Thread
{
    int x,y;
    MyThread(String name,int x,int y)
    {
        super(name);
        this.x=x;
        this.y=y;
        System.out.println(name+"created...");
    }
    public void run()
    {
        System.out.println(getName()+" started");
        for(int i = x; i <y;i++)
        {
            System.out.println(getName()+" " + i);
        }
        System.out.println(getName()+" finished");
    }
}
class Th06Constructor02
{
    public static void main(String[] args)
    {
        System.out.println("main Starts");
        MyThread ob=new MyThread("first thread",1,10);
        ob.start();

        MyThread ob1=new MyThread("second thread",11,20);
        ob1.start();
        System.out.println("main thread ends...");
    }
}