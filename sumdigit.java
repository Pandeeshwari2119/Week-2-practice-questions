import java.util.Scanner;
class sumdigit{
    public static void main(String[] args) {
        Scanner mp = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = mp.nextInt();
        int sum = getSumOfEvenDigits(number);
        System.out.println("Output: " + sum);
    }
    public static int getSumOfEvenDigits(int number) {
        int sum = 0;
        int temp = Math.abs(number);
        while (temp > 0) {
            int digit = temp % 10;
            if (digit % 2 == 0) {
                sum += digit;
            }
            temp /= 10;
        }

        return sum;
    }
}
