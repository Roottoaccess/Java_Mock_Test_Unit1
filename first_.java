import java.util.Scanner;
// Program: Input int array, print sum of evens & odds separately.
public class first_{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the limit of the array: ");
        int lmt = sc.nextInt();
        int x [] = new int[lmt];
        System.out.println("Enter the value one by one......");
        for(int i = 0; i < lmt; i++){
            x[i] = sc.nextInt();
        }
        System.out.println("Your array :- ");
        for(int i = 0; i < lmt; i++){
            // displaying the array.....
            System.out.print(x[i]+" ");
        } System.out.println();
        int sum_even = 0, sum_odd = 0;
        for(int i: x){
            if(i % 2 == 0){
                sum_even += i;
            }else{
                sum_odd += i;
            }
        }System.out.println("Even Number sum: "+sum_even); System.out.println("Odd Number sum: "+sum_odd);
    }
}