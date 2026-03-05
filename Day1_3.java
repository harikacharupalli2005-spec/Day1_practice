import java.util.Scanner;
import java.math.BigDecimal;

public class Day1_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        BigDecimal number = new BigDecimal(input);

        System.out.println(number.toPlainString());
        sc.close();
    }
}
/*
Sample Input 1:
12345.6789
Sample Output 1:
12345.6789

Sample Input 2:
0000123.4500
Sample Output 2:
123.4500
 */