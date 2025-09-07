import java.io.*;
public class FileHandling02
{
    public static void main(String[] args)
    {
           String dirname="../File Handling";
           File f1=new File(dirname);
           if(f1.isDirectory())
           {
                System.out.println("Contents of directory");
                String s[]=f1.list();
                for(int i=0; i<s.length; i++)
                {
                    File f=new File(dirname+"/"+s[i]);
                    if(f.isDirectory())
                    {
                        System.out.println(s[i]+" is a directory");
                    }
                    else
                    {
                        System.out.println(s[i]+"="+"is a file");
                    }

                }
           }
    }
}