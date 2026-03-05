import java.util.Scanner;

public class Day1_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String product = sc.nextLine();
        double price = sc.nextDouble();
        int quantity = sc.nextInt();

        System.out.printf("%-15s %10.2f %5d", product, price, quantity);
         sc.close();
    }
}
/*
Sample Input 1:
Laptop
55000.5
2
Sample Output 1:
Laptop              55000.50     2

Sample Input 2:
Pen Drive
799.99
5
Sample Output 2:
Pen Drive             799.99     5
 */