import java.util.Scanner;

class Sum1
{
    public static void main(String[] args)
    {
        Scanner ob=new Scanner(System.in);

        System.out.println("enter value between 0 to 1000=");
        int no=ob.nextInt();

        if(no<0 || no>1000)
        {
            System.out.println("enter number between 1 to 1000");
        }
        else
        {
            int sum=0;
            while(no>0)
            {
                sum=sum+no%10;
                no=no/10;
            }
            System.out.println("sum of entered number="+sum);
        }

    }
} 