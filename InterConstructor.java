public class constructor
{
    
    constructor()
    {
        System.out.println("hi from constructor");
    }


}
public class InnerConstructor {
    constructor ob=new constructor();
    System.out.print("object created form constructor");
}