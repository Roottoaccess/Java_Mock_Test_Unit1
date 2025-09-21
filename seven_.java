import java.util.Scanner;
public class seven_ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Program: Take array of Integer objects, find max using unboxing.
        System.out.print("Enter the limit: ");
        int lmt = sc.nextInt();

        Integer arr[] = new Integer[lmt]; // creating using the boxing method !!

        System.out.println("Enter "+ lmt +" values one by one");
        for(int i = 0; i < lmt; i++){
            // Taking the input from the user....
            arr[i] = sc.nextInt();
        }
        System.out.println("Your array elements are :- ");
        for(int i = 0; i < lmt; i++){
            System.out.print(arr[i]+" | ");
        }
        System.out.println();
        // Finding the max number.....
        int max = arr[0];
        for(int i = 1; i < lmt; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println("The Maximum number from the array is :- "+max);
    }
}