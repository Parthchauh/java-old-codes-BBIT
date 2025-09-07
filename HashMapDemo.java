import java.util.HashMap;

class HashMapDemo
{
    public static void main(String []args)
    {
        HashMap<String , Integer> ob=new HashMap<String , Integer>();
        System.out.println("size of Hash Map="+ob.size());

        ob.put("jan",1);
        ob.put("feb",2);
        ob.put("mar",3);
        ob.put("apr",4);

        System.out.println("HashMap elemnets="+ob);
        System.out.println("size of hashMap="+ob.size());

        System.out.println("hashMap contains key mar?="+ob.containsKey("mar"));
        System.out.println("hashMap contains value 3?="+ob.containsValue(3));

        ob.put("apr",5);
        ob.remove("jan");
        System.out.println("new hashmap size="+ob);
    }
}