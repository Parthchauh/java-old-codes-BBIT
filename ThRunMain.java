class Thrun implements Runnable
{
    Thread th;
    Thrun(String str)
    {
        th=new Thread(this,str);
        System.out.println("Child Thread Created...");
    }
    public void run()
    {
        System.out.println("Child Thread Started...");
        for(int i=0;i<10;i++)
        {
            System.out.println("Child Thread="+i);
        }
        System.out.println("Child Thread Finished...");
    }
}
class ThRunMain
{
    public static void main(String []args)
    {
    System.out.println("Main  Started...");
    Thrun ob=new Thrun("test");
    ob.th.start();

    for(int i=0;i<10;i++)
    {
        System.out.println("Main Tread="+i);
    }
    System.out.println("Main  Finished...");
    }
}