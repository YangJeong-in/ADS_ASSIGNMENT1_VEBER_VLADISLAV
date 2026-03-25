import java.util.Scanner;

public class Task3 {
//Write a recursive function that checks whether a number n is prime. A prime number is a number that is divisible only by 1 and itself.
    public static boolean isPrime(int n, int i) {
        if (n <= 2) return n == 2;
        if (n % i == 0) return false;
        if (i * i > n) return true;
        return isPrime(n, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (isPrime(n, 2))
            System.out.println("Prime");
        else
            System.out.println("Composite");
    }
}
