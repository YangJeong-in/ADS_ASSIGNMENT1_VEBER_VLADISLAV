import java.util.Scanner;
//Write a recursive function that counts the number of characters in a given string.
// The function should return the total number of characters in the string.
public class Task9{

    public static int count(String s) {
        if (s.equals("")) return 0;
        return 1 + count(s.substring(1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(count(s));
    }
}