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
            if(i==5)
            {
                suspend();
            }
        }
        System.out.println(getName()+" finished");
    }
}
class Th08SusRes
{
    public static void main(String[] args)
    {
        System.out.println("main Starts");
        MyThread ob=new MyThread("first thread",1,10);
        ob.start();

        System.out.println("Thread MyThread Running?"+ob.isAlive());
        try
        {
            Thread.sleep(1000);
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
        System.out.println("Thread MyThread Running?"+ob.isAlive());
        ob.resume();
        System.out.println("main thread ends...");
    }
}