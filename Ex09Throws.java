class Ex09Throws
{
    static void func() throws ArithmeticException
    {
        System.out.println("Inside Function...");
        throw new ArithmeticException();
    }
    public static void main(String []args)
    {
        try
        {
            func();
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e);   
        }
    }
}