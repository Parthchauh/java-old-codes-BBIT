class StringDemo
{
    public static void main(String[] args)
    {
        String str="hello world";
        String name="my name is parth chauhan";

        System.out.println(str.charAt(0));
        System.out.println(str.contains("hello"));
        System.out.println(str.format("hello world %s", name));
        System.out.println(str.length());
        String[] words = str.split(", ");
        System.out.println("Splitting the string by ', ':");
        for (String word : words) {
            System.out.println(word); // Output: Hello \n World!
        }
    }
}