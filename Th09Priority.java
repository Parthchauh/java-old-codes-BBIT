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
        for(int i = 0; i <20;i++)
        {
            System.out.println(getName()+" " + i);
        }
        System.out.println(getName()+" finished");
    }
}
class Th09Priority
{
    public static void main(String[] args)
    {
        System.out.println("main Starts");
        MyThread ob=new MyThread("first thread");
        MyThread ob1=new MyThread("second thread");

        ob.setPriority(Thread.MAX_PRIORITY-1);
        ob1.setPriority(Thread.MIN_PRIORITY+1);
        ob.start();
        ob1.start();

        System.out.println("priority of thread 1"+ob.getPriority());
        System.out.println("priority of thread 2"+ob1.getPriority());
        System.out.println("main thread ends...");
    }
}