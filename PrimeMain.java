import java.util.Scanner;
class PrimeMain
{
	public static void main(String []args)
	{
		Scanner ob=new Scanner(System.in);
		boolean prime=false;
		System.out.println("enter a ending number to find prime(ending range no)");
		int n1=ob.nextInt();
		
		for(int i=1;i<n1;i++)
		{
			for(int j=2;j<i;j++)
			{	
				if(i%j==0)
				{
					prime=true;
					break;
				}
			}
			if(!prime)
			{
				System.out.print(i+" ");
			}
			prime=false;
		}

	}
}