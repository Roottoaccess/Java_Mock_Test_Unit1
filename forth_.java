import java.util.Scanner;
class Calculator{
    int result = 0;
    public void add(int num1, int num2){
        this.result = num1 + num2;
        System.out.println("The result : "+this.result);
    }
    // Method overloadding......
    public void add(int num1, int num2, int num3){
        this.result = num1 + num2 + num3;
        System.out.println("Result: "+this.result);
    }
}


public class forth_ {
    public static void main(String[] args) {
        // Program: Demonstrate method overloading with Calculator class (multiple add methods).
        Scanner sc = new Scanner(System.in);
        Calculator obj = new Calculator();
        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();
        obj.add(num1, num2);

        System.out.print("Enter the third number: ");
        int num3 = sc.nextInt();
        obj.add(num1, num2, num3);
    }
}