import java.io.*;
public class FileHandling03
{
    public static void main(String[] args) throws Exception
    {
           String str="hello mota bhai?";
           byte buf[]=str.getBytes();

           OutputStream f0=new FileOutputStream("Test.txt",true);

        f0.write(buf);
        //    for(int i=0; i<buf.length;i++)
        //    {
        //     f0.write(buf[i]);
        //    }
           f0.close();
    }
}