class DemoException extends Exception
{
//    String name;
//    DemoException(String str)
//    {
//     this.name=str;
//    }
//    public String toString() 
//    {
//     return "DemoException="+name;
//    } 
}
class MainException
{
    public static void main(String []args)
    {
        try
        {
            throw new DemoException();
        }
        catch(DemoException e)
        {
            System.out.println(e);
        }
        System.out.println("program ends...");
    }
}