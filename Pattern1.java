import java.util.Scanner;
class SeqSearch
{
	public static void main(String []args)
	{	
		int a[]=new int[5],x;
		Scanner ob=new Scanner(System.in);
		System.out.println("enter array element");
		for(int i=0;i<a.length;i++)
			a[i]=ob.nextInt();
		System.out.println("enter element to be searched");
			x=ob.nextInt();	
		
		for(int i=0;i<4;i++)
		{
			if(a[i]==x)
			{
			System.out.println("element found at :"+i);
			}
			else
			{
			System.out.println("element not found");
			}
		}
	}
}