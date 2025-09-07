class Slow extends Thread
{
    public void run()
    {
        System.out.println("Thread slow started");
       try
       {
        for(int i=0; i<10 ; i++)
        {
            System.out.println("Thread slow=" + i);
            Thread.sleep(1000);
        }
       } 
       catch(InterruptedException e)
       {
        System.out.println(e); 
       }
        System.out.println("Thread slow finished");
    }
}
class Fast extends Thread
{
    public void run()
    {
        System.out.println("Thread fast started");
       try
       {
        for(int i=0; i<10 ; i++)
        {
            System.out.println("Thread Fast=" + i);
            Thread.sleep(500);
        }
       } 
       catch(InterruptedException e)
       {
        System.out.println(e); 
       }
        System.out.println("Thread fast finished");
    }
}

class DemoSlowFast
{
    public static void main(String[] args)
    {
    Slow ob=new Slow();
    ob.start();
    Fast ob1=new Fast();
    ob1.start();
    }
}