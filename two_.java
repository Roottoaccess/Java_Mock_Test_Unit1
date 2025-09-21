import java.util.Scanner;
public class two_ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your string: ");
        String str = sc.nextLine();
        // Removing the white space......
        String cleanstring = str.replaceAll("//s", "").toLowerCase();

        if(isPalindrom(cleanstring)){
            System.out.println("string is palindrom");
        } else {
            System.out.println("string is not palindrom");
        }
    }

    public static boolean isPalindrom(String s){
        int left = 0;
        int right = s.length() - 1;

        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left += 1;
            right -= 1;
        }
        return true;
    }
}
