class ShareMe
{
    void  display(String message)
    {
        System.out.print("[");
        System.out.print(message);
        try
        {
            Thread.sleep(1000);
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
        System.out.println("]");
    }
}
class User extends Thread
{
    ShareMe resourse;
    String message;
    User(ShareMe resourse, String s)
    {
        this.resourse=resourse;
        message=s;
    }
    public void run()
    {
        synchronized(resourse)
        {
        resourse.display(message);
        }
    }
}
class Th10Sync
{
    public static void main(String []args) 
    {
    System.out.println("Main Starts");
    ShareMe resourse=new ShareMe();

    User ob=new User(resourse,"one");
    User ob1=new User(resourse,"two");
    User ob2=new User(resourse,"three");

    ob.setPriority(Thread.MIN_PRIORITY)
    ob.start();
    ob1.start();
    ob2.start();
    
    System.out.println("Main Ends...");
    }
}