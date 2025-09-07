import java.util.Scanner;
class Fibo
{
    public static void main(String[] args)
    {
        int firstterm=0;
        int secondterm=1;
        int nextterm=0;

        Scanner ob=new Scanner(System.in);
        System.out.println("enter number=");
        int n=ob.nextInt();

        for(int i=0;i<n;i++)
        {
            System.out.print(firstterm);
            nextterm=firstterm+secondterm;
            firstterm=secondterm;
            secondterm=nextterm;
        }
    }
}