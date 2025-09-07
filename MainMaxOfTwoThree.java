class MaxOfTwoThree
{
    int a,b,c;
    int max(int a,int b)
    {
        this.a=a;
        this.b=b;
        return a>b?a:b;
    }
    int max(int a,int b,int c)
    {
        this.a=a;
        this.b=b;
        this.c=c;
        return (a>b)?((a>c)?a:c):((b>c)?b:c);
    }
}
class MainMaxOfTwoThree {
    public static void main(String[] args) {
        MaxOfTwoThree m=new MaxOfTwoThree();
        int two=m.max(10,20);
        int three=m.max(10,20,30);
        System.out.println(two);
        System.out.println(three);
    }
}
