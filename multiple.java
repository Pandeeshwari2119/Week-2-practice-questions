import java.util.Scanner;
public class multiple{
    public static void main(String[] args) {
        Scanner mp = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = mp.nextInt();
        int product = getProductOfDigits(number);
        System.out.println("Output: " + product);
    }
    public static int getProductOfDigits(int number) {
        int product = 1;
        int temp = Math.abs(number);
        if (temp == 0) return 0;
        while (temp > 0) {
            int digit = temp % 10;
            product *= digit;
            temp /= 10;
        }

        return product;
    }
}
