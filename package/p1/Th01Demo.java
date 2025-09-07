class Th01Demoex extends Thread
{
    void run()
    {
        System.out.println("Thread started");
        for(int i=0; i<10 ; i++)
        {
            System.out.println("Thread" + i);
        }
        System.out.println("Thread finished");
    }
}
class Th01Demo
{
    Th01Demoex ob=new Th01Demoex();
    ob.start();

    for(int i=0;i<10;i++)
    {
        System.out.println("From Main" + i);
    }
}