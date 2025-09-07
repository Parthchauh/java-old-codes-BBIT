class Hello extends Thread
{
    public void run()
    {
        for(int i=0;i<5;i++)
        {
            System.out.println("hello");
            try
            {
                Thread.sleep(2000);
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }
        }
    }
}
class World extends Thread
{
    public void run()
    {
        System.out.println("world");
        try
        {
            Thread.sleep(4000);
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
    }
}
class MainTh
{
    public static void main(String args[]) throws InterruptedException
    {
        Hello h=new Hello();
        World w=new World();
        
        h.start();
        w.start();

        try
        {
            h.join();
            w.join();
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
        System.out.println("main ends");
    }
}