import java.util.Scanner;
class harshad{
public static void main(String[] args) {
        Scanner mp = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = mp.nextInt();
        if (isHarshad(number)) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not Harshad Number");
        }
    }
    public static boolean isHarshad(int number) {
        int sumOfDigits = 0;
        int temp = number;
        while (temp > 0) {
            sumOfDigits += temp % 10;
            temp /= 10;
        }

        return number % sumOfDigits == 0;
    }
}
