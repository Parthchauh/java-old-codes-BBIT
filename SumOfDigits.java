import java.util.Scanner;
class SumOfDigits{
        public static void main(String[] args) {
            Scanner ob=new Scanner(System.in);
            int num=ob.nextInt();

            String noasstr=String.valueOf(num);

            int sum=0;
            for(int i=0;i<noasstr.length();i++)
            {
            sum+=Character.getNumericValue(noasstr.charAt(i));
            }
            System.out.println("The sum of digits in " + num + " is " + sum);
            ob.close();
        }
}