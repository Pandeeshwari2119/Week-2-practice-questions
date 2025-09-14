import java.util.Scanner;
class reverse{
    public static void main(String[] args) {
        Scanner mp = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = mp.nextInt();
        int reversed = reverseNumber(number);
        System.out.println("Output: " + reversed);
    }
    public static int reverseNumber(int number) {
        int reversed = 0;
        while (number != 0) {
            int digit = number % 10;         
            reversed = reversed * 10 + digit; 
            number /= 10;                    
        }

        return reversed;
    }
}
