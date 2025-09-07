class Th12LifeCycleMain extends Thread
{
    public void run()
    {
        System.out.println("Thread started");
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
class Th12LifeCycle
{
    public static void main(String[] args)
    {
    Th12LifeCycleMain ob=new Th12LifeCycleMain();
    System.out.println("Thread LifeCycle:-"+ob.getState());
    ob.start();
    System.out.println("Thread LifeCycle:-"+ob.getState());

    try
       {
        for(int i=0; i<10 ; i++)
        {
            System.out.println("Main=" + ob.getState());
            Thread.sleep(5);
        }
        ob.join(1);
       } 
       catch(InterruptedException e)
       {
        System.out.println(e); 
       }
       System.out.println("Thread LifeCycle:-"+ob.getState());
    }
}