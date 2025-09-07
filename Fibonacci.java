import java.util.Scanner;

class Fibonacci
{
    public static void main(String[] args)
    {
        int fno=0;
        int sno=1;
        Scanner ob=new Scanner(System.in);
        System.out.println("enter the number");
        int n=ob.nextInt();

        System.out.println("Fibonacci Series till " + n + " terms:");


        for(int i=2;i<=n;i++)
        {
           System.out.print(fno+ ", ");
           int next=fno+sno;
           fno=sno;
           sno=next;
        }
    }
}