import java.util.*;

public class Day1_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            result.append(String.format("\\u%04X", (int) input.charAt(i)));
        }

        System.out.println(result);
        sc.close();
    }
}