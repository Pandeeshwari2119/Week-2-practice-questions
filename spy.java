import java.util.Scanner;
class spy{
public static void main(String[] args) {
        Scanner mp = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = mp.nextInt();
        if (isSpyNumber(number)) {
            System.out.println("Spy Number");
        } else {
            System.out.println("Not Spy Number");
        }

        
    }
    public static boolean isSpyNumber(int number) {
        int sum = 0;
        int product = 1;
        int temp = number;

        while (temp > 0) {
            int digit = temp % 10;
            sum += digit;
            product *= digit;
            temp /= 10;
        }

        return sum == product;
    }
}
