class Constructor
{
    
    Constructor(String name)
    {
        System.out.println("hi my name is="+name+"and i am from constructor");
    }


}
class InnerConstructor extends Constructor {
    public static void main(String[] args) {
        Constructor ob=new Constructor("parth");   
    }
}