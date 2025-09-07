class Staticvar
{
    static int counter=0;
    int x;

    Staticvar(int a)
    {   
        counter++;
        x=a;
    }
}
class varmain {
    public static void main(String[] args) {
        
        Staticvar ob=new Staticvar(10);
        System.out.println("Total objects="+Staticvar.counter);
        System.out.println("value of that object is="+ob.x);
        
        Staticvar ob1=new Staticvar(20);
        System.out.println("Total objects="+Staticvar.counter);
        System.out.println("value of that object is="+ob1.x);

    }    
}
