class MyThread extends Thread
{
    MyThread(String name)
    {
        super(name);
        System.out.println(name+"created...");
    }
    public void run()
    {
        System.out.println(getName()+" started");
        for(int i = 0; i <10;i++)
        {
            System.out.println(getName()+" " + i);
        }
        System.out.println(getName()+" finished");
    }
}
class Th06Constructor
{
    public static void main(String[] args)
    {
        System.out.println("main Starts");
        MyThread ob=new MyThread("first thread");
        ob.start();

        MyThread ob1=new MyThread("second thread");
        ob1.start();
        System.out.println("main thread ends...");
    }
}