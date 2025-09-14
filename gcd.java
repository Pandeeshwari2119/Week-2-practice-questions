import java.util.Scanner;
class gcd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int gcd = findGCD(a, b);
        System.out.println("Output: " + gcd);
    }
    public static int findGCD(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
         while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
