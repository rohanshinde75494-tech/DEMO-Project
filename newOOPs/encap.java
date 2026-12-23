import java.util.Scanner;
public class encap {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Amount : ");
        int am=sc.nextInt();
        bankbal b=new bankbal();
        b.deposit(am);
        b.show();
        b.credit(am);
        b.show();



    }
    
}
class bankbal{
    private double balance=1000.0;
    public void deposit(int amount)
    {
        balance+=amount;
        
    }
    public void credit(int amount)
    {
        balance-=amount;
    }
    public void show()
    {
        System.out.println(balance);
    }

}
