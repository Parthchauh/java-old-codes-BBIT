class CopyCon
{
    int length,width;
    CopyCon()
    {
      this.length=0;
      this.width=0;
    }
    CopyCon(CopyCon ob)
    {
        this.length=ob.length;
        this.width=ob.width;
    }
    void set_val(int length,int width)
    {
        this.length=length;
        this.width=width;
    }
    void disp()
    {
        System.out.println(length+" "+width);
    }
}
class Main2CopyCon
{
    public static void main(String[] args) {
        CopyCon ob=new CopyCon();
        ob.set_val(10,20);
        CopyCon ob2=new CopyCon(ob);
        ob.disp();
        ob2.disp();
    }
}