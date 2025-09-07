import java.io.*;
public class FileHandling04
{
    public static void main(String[] args)
    {
        File infile = new File("Test.txt");
        File outfile = new File("Output.txt");

        FileReader in=null;
        FileWriter out=null;

        try
        {
            in=new FileReader(infile);
            out=new FileWriter(outfile);

            int ch;
            ch=in.read();
            while(ch!=-1)
            {
                System.out.print((char)ch);
                out.write(ch);
                ch=in.read();
            }
            in.close();
            out.close();
            System.out.println("Program ends...");
        }
        catch(IOException e)
        {
            System.out.println(e);
            System.exit(-1);
        }
    }
}