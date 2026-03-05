import java.util.Scanner;

public class Day1_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long num = sc.nextLong();

        long bit4 = (num >> 4) & 1;
        long bit16 = (num >> 16) & 1;
        long bit32 = (num >> 32) & 1;

        System.out.println(bit4);
        System.out.println(bit16);
        System.out.println(bit32);
        sc.close();
    }
}

//Formula to extract nth bit is    [(number >> n) & 1]


/*
Sample Input 1:
65536
Sample Output 1:
0
1
0

Sample Input 2:
4294967296
Sample Output 2:
0
0
1
 */