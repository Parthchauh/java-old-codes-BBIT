import java.util.HashSet;

class HashSetDemo
{
    public static void main(String []args)
    {
        HashSet<String> ob=new HashSet<String>();
        System.out.println("size of Hash Set="+ob.size());

        ob.add("jan");
        ob.add("feb");
        ob.add("mar");
        ob.add("apr");

        System.out.println("HashSet elemnets="+ob);
        System.out.println("size of hashset="+ob.size());

        System.out.println("hashset contains="+ob.contains("mar"));
        System.out.println("hashset contains="+ob.contains("sep"));
    }
}