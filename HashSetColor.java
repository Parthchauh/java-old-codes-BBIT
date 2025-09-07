import java.util.HashSet;

class HashSetColor
{
    public static void main(String []args)
    {
        HashSet<String> hs=new HashSet<>();
        hs.add("red");
        hs.add("green");
        hs.add("blue");
        hs.add("yellow");
        hs.add("black");

        for(String color:hs)
        {
            System.out.println(color);
        }
    }

}