class Ex02Demo
{
    public static void main(String []args)
    {
        int arr[] ={1,2,3,4,5,6,7,8,9,10,11};
        System.out.println(arr[2]);

        try
        {
            System.out.println(arr[9]);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Array index out of bounds");
            System.out.println("program ends...");
        }
    }
}