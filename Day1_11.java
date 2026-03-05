import java.util.*;

public class Day1_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);

        if (Character.isLetter(ch)) {
            System.out.println("Letter");
            if (Character.isUpperCase(ch))
                System.out.println("Uppercase");
            else
                System.out.println("Lowercase");
        } 
        else if (Character.isDigit(ch)) {
            System.out.println("Digit");
        } 
        else if (Character.isWhitespace(ch)) {
            System.out.println("Whitespace");
        } 
        else {
            System.out.println("Other Symbol");
            sc.close();
        }
    }
}
/*
Sample Input 1:
A
Sample Output 1:
Letter
Uppercase

Sample Input 2:
b
Sample Output 2:
Letter
Lowercase

Sample Input 3:
5
Sample Output 3:
Digit

Sample Input 4:
 
Sample Output 4:
Whitespace

Sample Input 5:
@
Sample Output 5:
Other Symbol
 */