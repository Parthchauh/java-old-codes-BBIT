class Ex06NestedTry
{
    public static void main(String []args)
    {
        int n=args.length;
        int ans=0;
        int []arr={1,2,3,4,5};

        try
        {
            ans=420/n;
            System.out.println("Outer Try"+ans);
            try
            {
                ans=420/(n-1);
                System.out.println("Inner Try"+ans);
                if(n==2)
                {
                    System.out.println(arr[5]);
                }
            }
            catch(ArrayIndexOutOfBoundsException e)
            {
                System.out.println("array index out of bounds...");
            }
        }
        catch(Exception e1)
        {
            System.out.println("divide by zero error...");
        }
       System.out.println("Program ends...");
    }
}