class Ex05Multicatch
{
    public static void main(String []args)
    {
        int n=args.length;
        int ans=0;
        int []arr={1,2,3,4,5};

        try
        {
            ans=420/n;
            System.out.println("Division performed..."+ans);
            System.out.println(arr[5]);
        }
        
         catch(Exception e)
        {
            System.out.println("Array index out of bounds");
        }
        catch(Exception e1)
        {
            System.out.println("divide by zero error...");
        }
       
       
    }
}