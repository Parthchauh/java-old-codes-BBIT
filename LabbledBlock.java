class LabbledBlock
{
	public static void main(String []args)
	{
		one:
		{
			System.out.println("one starts...");
			two:
			{
				if(true)
				   break two;
				System.out.println("two ends...");
			}
		System.out.println("one ends..");
		}
	}
}
		