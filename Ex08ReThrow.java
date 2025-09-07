class Ex08ReThrow
{
    static void func() throws ArrayIndexOutOfBoundsException
    {
        System.out.println("Inside Throws..");
        
    }
    public static void main(String []args)
    {
        
        try
        {
            try
            {
                throw new ArrayIndexOutOfBoundsException(); 
            }
            catch(ArrayIndexOutOfBoundsException e)
            {
                System.out.println("Explicitly called exeption.\n"+e);
                throw e;
            }
        }
        catch(ArrayIndexOutOfBoundsException e1)
        {
            System.out.println("Rethrown exception.\n"+e1);
        }
       System.out.println("Program ends...");
    }
}