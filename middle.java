import java.util.Scanner;
class middle{
    public static void main(String[] args) {
        Scanner mp= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = mp.nextInt();
        int centerDigit = getCenterDigit(number);
        System.out.println("Output: " + centerDigit);
    }
    public static int getCenterDigit(int number) {
        String numStr = String.valueOf(number);
        int length = numStr.length();

        if (length % 2 == 0) {
            return -1; 
        } else {
            int middleIndex = length / 2;
            return Character.getNumericValue(numStr.charAt(middleIndex));
        }
    }
}
