import java.util.Scanner;
public class pallindrome{
    public static void main(String[] args) {
        Scanner mp= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = mp.nextInt();
        if (isPalindrome(number)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
    public static boolean isPalindrome(int number) {
        int original = number;
        int reversed = 0;

        while (number != 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        return original == reversed;
    }
}
