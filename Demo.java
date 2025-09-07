class Faculty
{
	Faculty(String name,int no)
	{
		this.name=name;
		this.no=no;
	}
	abstaract int getsal();
}
class RegFac extends Faculty
{
	int regsal;
	RegFac(String name,int no)
	{
		
		this.name=super.name;
		this.no=super.no;
	}
	int getsal()
	{
		int bs=10000,da=500;hra=1000;
		return bs+da+hra;
	}
}
class VisFac extends Faculty
{
	VisFac(String name,int no)
	{
		this.name=super.name;
		this.no=super.no;
	}
	int getsal()
	{
		int rate=250,hour=5;
		return rate*hour;
	}
}
class MainFac
{
	public static void main(String []args)
	{
		RegFac ob=new RegFac("Amit",20);
		System.out.println(ob.getsal());
		
		VisFac ob2=new VisFac("HKP",30);
		System.out.println(ob2.getsal());
	}
}


	