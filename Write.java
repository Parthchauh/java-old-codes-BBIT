import java.io.*;

class Write12
{
    public static void main(String[] args)
    {
        BufferedWriter writer = new BufferedWriter(new Filewriter("example.txt"));
        writer.write("Hello, this is a text file.\n");
    }
}