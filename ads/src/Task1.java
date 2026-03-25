import java.util.Scanner;
//Write a recursive function that takes an integer as input and prints every digit of the given number on a separate line.
public class Task1 {

    public static void printDigits(int n) {
        if (n < 10) {
            System.out.println(n);
            return;
        }
        printDigits(n / 10);
        System.out.println(n % 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        printDigits(number);
    }
}