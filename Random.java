import java.util.Random;

public class DiceRolling {
    public static void main(String[] args) {

        Random random = new Random();

        int[] numbers = new int[13];

        int first;
        int second;
        int sum;

        for (int i = 1; i <= 36000000; i++) {

            first = random.nextInt(6) + 1;
            second = random.nextInt(6) + 1;

            sum = first + second;

            numbers[sum] = numbers[sum] + 1;
        }

        System.out.println("Sum     Count");

        for (int i = 2; i <= 12; i++) {
            System.out.println(i + "       " + numbers[i]);
        }
    }
}