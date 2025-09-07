import java.io.*;
class FileHandling05
{
    public static void main(String[] args) throws IOException
    {
        InputStreamReader isr=new InputStreamReader(System.in);
        BufferedReader br=new BufferedReader(isr);

        String id,name;
        System.out.println("Enter id...");
        id=br.readLine();
        System.out.println("Enter Name...");
        name=br.readLine();

        System.out.println("Stsudet Id="+id);
        System.out.println("Stsudet Name="+name);

        System.out.println("ends...");
    }
}