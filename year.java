import java.util.Scanner;
public class year 
{
    public static void main(String[] args) {
        Scanner ob=new Scanner(System.in);
        int year1;
        String months[]={"jan","feb","march","arp","may","june","July","aug","sep","oct","nov","dec"};
        int days[]={31,28,31,30,31,30,31,31,30,31,30,31};
        System.out.println("enter year:");
        year1=ob.nextInt();
        if((year1%4==0 && year1%100!=0)||(year1%400==0))
        {
            days[1]=29;
        }
        for(int i=0;i<months.length;i++)
        System.out.println(months[i]+' '+days[i]);
    }
    
}