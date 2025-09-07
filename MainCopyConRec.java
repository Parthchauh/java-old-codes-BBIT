class CopyConRec
{
	int length,width,area;
	CopyConRec(int length,int width){
		this.length=length;
		this.width=width;
	}
	CopyConRec(CopyConRec ob)
	{
		this.length=ob.length;
		this.width=ob.width;
	}
	void area()
	{
		this.area=this.length*this.width;
	}
	void Dis()
	{
		System.out.println("length="+length);
		System.out.println("width="+width);
		System.out.println("area of Rectangle is="+area);
	}
}
class MainCopyConRec
{
	public static void main(String []a)
	{

		CopyConRec ob=new CopyConRec(20,10);
		CopyConRec ob2=new CopyConRec(ob);

		ob.area();
		ob.Dis();
		
		ob2.area();
		ob2.Dis();
	}
}