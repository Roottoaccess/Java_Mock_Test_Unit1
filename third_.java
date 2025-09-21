import java.util.Scanner;
class BankAccount{
    int deposite; int withdraw; int check_balance = 0;
    Scanner sc = new Scanner(System.in);
    public void deposite(){
        System.out.print("Enter the deposite amount: ");
        deposite = sc.nextInt();
    }
    public void withdraw(){
        System.out.print("Enter the withdraw amount: ");
        withdraw = sc.nextInt();
    }
    public void checkBalance(){
        check_balance = deposite - withdraw;
        System.out.println("The balance after withdraw the amount: "+check_balance);
    }
}
// This is the main class......
public class third_ {
    public static void main(String[] args) {
        // Create BankAccount class with deposit, withdraw, checkBalance.
        // Creating the object of the bank class.....
        BankAccount obj = new BankAccount();
        obj.deposite();
        obj.withdraw();
        obj.checkBalance();
    }
}