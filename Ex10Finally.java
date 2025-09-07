class Ex10Finally
{
    public static void main(String []args)
    {
        try
        {
            System.out.println("Inside Try");
            throw new ArithmeticException();
            // return; 
        }
        catch(ArithmeticException e)
        {
            System.out.println("Inside catch");
            System.out.println(e);   
        }
        finally
        {
            System.out.println("Inside Finally");
        }
        //System.out.println("Main ends...");
    }
}