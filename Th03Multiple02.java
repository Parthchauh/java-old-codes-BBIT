class Th03Multipleex01 extends Thread
{
    public void run()
    {
        System.out.println("Thread Th03Multipleex01 started");
        for(int i=0; i<10 ; i++)
        {
            System.out.println("Thread Th03Multipleex01 Iterations=" + i);
        }
        System.out.println("Thread Th03Multipleex01 finished");
    }
}
class Th03Multipleex02 extends Thread
{
    public void run()
    {
        System.out.println("Thread Th03Multipleex02 started");
        for(int i=0; i<10 ; i++)
        {
            System.out.println("Thread Th03Multipleex02 Iterations=" + i);
        }
        System.out.println("Thread Th03Multipleex02 finished");
    }
}
class Th03Multiple02
{
    public static void main(String[] args)
    {
    System.out.println("main statrs");
    Th03Multipleex01 ob=new Th03Multipleex01();
    ob.start();
    Th03Multipleex02 ob1=new Th03Multipleex02();
    ob1.start();

    // for(int i=0; i<10 ; i++)
    // {
    //     System.out.println("From Main=" + i);
    // }
    System.out.println("Main Ends");
    }
}