import java.io.*;
public class FileHandling01
{
    public static void main(String[] args)
    {
        try
        {
            File ob=new File("Test.txt");

            if(ob.createNewFile())
            {
                System.out.println("File is created successfully...");
            }
            else
            {
                System.out.println("File is already exist...");
            }
        }
        catch(IOException e)
        {
            System.out.println(e);
        }
    }
}