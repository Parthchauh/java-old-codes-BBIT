class constructor
{
    
    constructor()
    {
        System.out.println("hi from constructor");
    }


}
public class InnerConstructor {
    public static void main(String[] args) {
        constructor ob=new constructor();
        System.out.println("object created for constructor");  
    }
 
}