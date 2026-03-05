import java.util.Scanner;
import java.math.BigInteger;

public class Day1_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BigInteger p1 = sc.nextBigInteger();
        BigInteger p2 = sc.nextBigInteger();
        BigInteger p3 = sc.nextBigInteger();

        BigInteger total = p1.add(p2).add(p3);

        System.out.println(total);

        sc.close();
    }
}