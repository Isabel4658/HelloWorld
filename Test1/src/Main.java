import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scaner = new Scanner(System.in);
        System.out.println("Input number!");
        int number = scaner.nextInt();
        int result = 0;

        for (int i = 1; i <= number; i++) {
            result += i;
        }
        System.out.println("Sum = " + result);
    }
}