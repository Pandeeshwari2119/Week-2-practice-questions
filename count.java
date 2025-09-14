import java.util.Scanner;
class count {
    public static void main(String[] args) {
        Scanner mp = new Scanner(System.in);
        int number = mp.nextInt();
        String numberStr = Integer.toString(Math.abs(number)); 
        System.out.println(numberStr.length());
        mp.close();
    }
}
