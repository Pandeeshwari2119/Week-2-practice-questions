import java.util.Scanner;
class right {
    public static void main(String[] args) {
        Scanner mp = new Scanner(System.in);
        System.out.print("Enter the numbers: ");
        int number = mp.nextInt();
        if (number == 0) {
            System.out.print(0);
        } else {
            while (number > 0) {
                int digit = number % 10;  
                System.out.print(digit + " ");
                number = number / 10;    
            }
        }
       mp.close();
    }
}
