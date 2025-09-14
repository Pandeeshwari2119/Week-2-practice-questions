import java.util.Scanner;
public class left {
    public static void main(String[] args) {
        Scanner mp = new Scanner(System.in);
        int number = mp.nextInt();
        String numberStr = Integer.toString(number);
        for (int i = 0; i < numberStr.length(); i++) {
            System.out.print(numberStr.charAt(i));
            if (i < numberStr.length() - 1) {
                System.out.print(" ");
            }
        }
        mp.close();
    }
}
