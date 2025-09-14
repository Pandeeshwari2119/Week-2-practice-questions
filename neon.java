import java.util.Scanner;
class neon{
public static void main(String[] args) {
        Scanner mp = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = mp.nextInt();
        if (isNeonNumber(number)) {
            System.out.println("Neon Number");
        } else {
            System.out.println("Not Neon Number");
        }
    }
    public static boolean isNeonNumber(int number) {
        int square = number * number;
        int sumOfDigits = 0;

        while (square > 0) {
            sumOfDigits += square % 10;
            square /= 10;
        }

        return sumOfDigits == number;
    }
}
