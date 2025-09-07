class Th03Multipleex extends Thread
{
    public void run()
    {
        System.out.println("Thread started");
        for(int i=0; i<10 ; i++)
        {
            System.out.println("Thread=" + i);
        }
        System.out.println("Thread finished");
    }
}
class Th03Multiple
{
    public static void main(String[] args)
    {
    Th03Multipleex ob=new Th03Multipleex();
    ob.start();
    Th03Multipleex ob1=new Th03Multipleex();
    ob1.start();

    for(int i=0; i<10 ; i++)
    {
        System.out.println("From Main=" + i);
    }
    System.out.println("Main Ends");
    }
}