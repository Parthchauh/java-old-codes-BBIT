class Th03Demo extends Thread
{
    public static void main(String[] args)
    {
    Thread ob=Thread.currentThread();
    System.out.println("Current Thread Name:"+ob);
    ob.setName("MyThreadName");
    System.out.println("changed Thread Name:"+ob);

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