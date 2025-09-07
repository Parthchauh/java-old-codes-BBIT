class Ex07Throw
{
    public static void main(String []args)
    {
        int n=args.length;
        
        int ans=0;
        int []arr={1,2,3,4,5};

        try
        {
            if(n==4)
            {
                throw new ArrayIndexOutOfBoundsException("my exception");
            }
        }
        catch(ArrayIndexOutOfBoundsException e1)
        {
            System.out.println("Array index out of bounds\n"+e1);
        }
       System.out.println("Program ends...");
    }
}