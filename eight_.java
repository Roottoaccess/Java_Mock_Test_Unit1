import java.util.Scanner;
public class eight_ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String input = sc.nextLine();
        StringBuilder str = new StringBuilder(input);

        String rev_str = str.reverse().toString(); // Converting from the object to the string

        System.out.println("The reversed string: "+rev_str);
    }
}
