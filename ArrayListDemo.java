import java.util.ArrayList;

class ArrayListDemo
{
    public static void main(String []args)
    {
        ArrayList<String> arr=new ArrayList<String>();
        arr.add("A");
        arr.add("B");
        arr.add("C");
        arr.add("D");

        System.out.println("ArrayList Elements="+arr);
        System.out.println("size of array list="+arr.size());

        arr.remove("C");
        System.out.println("ArrayList Elements="+arr);

        System.out.println("Index of C="+arr.indexOf("B"));
        System.out.println("Arraylist element at index"+arr.get(0));

        arr.set(0,"X");
        System.out.println("ArrayList Elements="+arr);

        for(String i : arr)
        {
            System.out.println(i);
        }

    }
}