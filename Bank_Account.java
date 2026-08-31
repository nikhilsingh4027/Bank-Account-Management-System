import java.util.Scanner;
class Bank_Account{
    void accountHolder(){
        String name;
        String IFSE;
        int Amount,Deposite,Withdrawal;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter User Name:");
        name = sc.nextLine();
        System.out.println("Enter IFSE Code:");
        IFSE = sc.nextLine();
        System.out.println("Enter Amount:");
        Amount = sc.nextInt();
        System.out.println("Deposite Amount:");
        Deposite=sc.nextInt();
        Amount += Deposite;
        System.out.println("Total Amount:"+ Amount);
        System.out.println("Withdrawal Amount:");
        Withdrawal = sc.nextInt();
        Amount -= Withdrawal;
        System.out.println("Total Amount:"+Amount);
    
    }
    public static void main(String[] args) {
        Bank_Account obj=new Bank_Account();
        obj.accountHolder();
        
    }

}