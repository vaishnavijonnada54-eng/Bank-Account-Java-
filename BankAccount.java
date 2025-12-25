import java.util.Scanner;

public class BankAccount {
    String name;
    int account_number;
    int balance;

    void deposit()
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Deposit Amount:");
        int a=sc.nextInt();
        balance+=a;
        System.out.println("Deposited Amount:"+a);
    }
    void withdraw()
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Withdraw Amount:");
        int b=sc.nextInt();
        if (balance<b)
        {
            System.out.println("Insufficient Balance!");
        }
        else {
            balance-=b;
            System.out.println("WITHDRAWN AMOUNT:" + b);
        }
    }

    void display()
    {
        System.out.println("ACCOUNT HOLDER:" +name + "\nACCOUNT NUMBER:" + account_number +
                "\nFINAL AMOUNT:" + balance);
    }
    public static void main(String[] args)
    {
        BankAccount obj=new BankAccount();
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Account Holder Name:");
        obj.name=sc.nextLine();
        System.out.print("Enter Account Number:");
         obj.account_number=sc.nextInt();
        obj.balance=2000;
        obj.deposit();
        obj.withdraw();
        obj.display();
    }
}
