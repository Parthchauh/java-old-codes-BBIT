class break_continueWithlabbledloop
{
	public static void main(String []args)
	{
		outer:for(int i=1;i<=3;i++)
		{	
			inner:for(int j=1;j<=5;j++)
			{
				if(j==4)
				break outer;
				System.out.print(" "+j);
			}
			System.out.println();
		}
	}
}