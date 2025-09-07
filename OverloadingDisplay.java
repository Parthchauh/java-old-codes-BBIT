import java.util.*;
class Disp_Overloading
{
    int length,width;
    Disp_Overloading(int length,int width)
    {
        this.length=length;
        this.width=width;
        System.out.println(this.length*this.width);
    }
}

/**
 * OverloadingDisplay
 */
public class OverloadingDisplay {

    public static void main(String[] args) 
    {
        Disp_Overloading obj=new Disp_Overloading();
        obj.Disp_Overloading(10,20);
    }
}