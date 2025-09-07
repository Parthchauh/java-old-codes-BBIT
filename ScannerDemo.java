import java.util.Scanner;

class ScannerDemo
{
	public static void main(String []args)
	{
		Scanner ob=new Scanner(System.in);

		System.out.print("Enter name=");
		String name=ob.nextLine();

		System.out.println("Name="+name);
	}
}