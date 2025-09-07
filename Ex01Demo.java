class Ex01Demo
{
    public static void main(String []args)
    {
        int n=args.length;
        int ans=0;
        try
        {
            ans=420/n;
            System.out.println("Division performed...");
            System.out.println(ans);
        }
        catch(Exception e)
        {
            ans=-999;
            System.out.println("Divide by zero Error.");
            System.out.println("program ends...");
        }
    }
}