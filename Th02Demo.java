class Th02Demoex extends Thread
{
    public void run()
    {
        System.out.println("Thread started");
        System.out.println(this);
       try
       {
        for(int i=0; i<10 ; i++)
        {
            System.out.println("Thread=" + i);
            Thread.sleep(1000);
        }
       } 
       catch(InterruptedException e)
       {
        System.out.println(e); 
       }
        System.out.println("Thread finished");
    }
}
class Th02Demo
{
    public static void main(String[] args)
    {
    Th02Demoex ob=new Th02Demoex();
    ob.start();

    try
       {
        for(int i=0; i<10 ; i++)
        {
            System.out.println("Main=" + i);
            Thread.sleep(500);
        }
       } 
       catch(InterruptedException e)
       {
        System.out.println(e); 
       }
    }
}