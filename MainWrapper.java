class MainWrapper
{

	public static void main(String []args)
	{ 
		Integer ob1=Integer.valueOf("34");
		int a=10;
		Integer b=10;
		
		System.out.println("using value of integer="+ob1);
		System.out.println("object numerical to integer numerical="+b.intValue());
		System.out.println("primitive numerical to string numerical="+Integer.toString(a));
		System.out.println("string numerical to object numerical="+Integer.valueOf(10));
		System.out.println("object numerical to String Numerical="+Integer.parseInt("10"));
	}
}	