public class Day1_13 {
    public static void main(String[] args) {

        double sum = 0.0;

        for (int i = 0; i < 10; i++) {
            sum += 0.1;
        }

        double multiply = 0.1 * 10;

        System.out.println("Loop Addition: " + sum);
        System.out.println("Direct Multiply: " + multiply);
    }
}
/*
Loop Addition: 0.9999999999999999
Direct Multiply: 1.0
 */