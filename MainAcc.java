class Acc
{
    void Withdrawal(double amount)
    {
        double bal=0.0;
        if(amount>bal)
        {
            bal=bal-amount;
            System.out.println("your balance is="+bal);
        }
        else
        {
            System.out.println("Invalid Amount");
        }
    }
    void Deposite(double amount)
    {
       double bal=0.0;
       if(amount<=bal)
       {
            bal=bal+amount;
            System.out.println("your balance is="+bal);
       }
    }
}
class MainAcc 
{
    public static void main(String[] args)
    {
        Acc ob=new Acc();
        ob.Deposite(1000.90);
        ob.Withdrawal(100.90);
    }
}
