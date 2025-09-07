class Bitwise 
{   
     public static void main(String []args)
    {
        int a=4;
        int b=4;
        System.out.println("bitwise and="+(a&b));
        System.out.println("bitwise OR="+(a|b));
        System.out.println("ExOr="+(a^b));
        System.out.println("bitwise complement of a="+(~a));
        System.out.println("bitwise complement of b="+(~b));
        System.out.println("bitwise left shift="+(a<<1));
        System.out.println("bitwise right shift="+(a>>1));
        System.out.println("bitwise triple right shift="+(-4>>>2));
        System.out.println(Integer.toBinaryString(-4));
        System.out.println(Integer.toHexString(a));

    }

}
