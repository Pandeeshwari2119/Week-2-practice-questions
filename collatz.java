import java.util.Scanner;
class collatz {

    public static void main(String[] args) {
        Scanner mp = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = mp.nextInt();
        System.out.print("Output: ");
        printCollatzSequence(number);
        
    }
    public static void printCollatzSequence(int n) {
        while (n != 1) {
            System.out.print(n + ", ");
            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
        }
        System.out.println("1"); 
    }
}
