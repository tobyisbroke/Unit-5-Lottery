import java.util.Random;
import java.util.Scanner;

public class Lottery {

    private static final int NUMBERS = 3;
    private static final int MAX_DIGIT = 9;

    public static void main(String[] args) {
        Random generator = new Random();
        Scanner input = new Scanner(System.in);

        int[] winning = new int[NUMBERS];
        for (int i = 0; i < NUMBERS; ++i) {
            winning[i] = generator.nextInt(MAX_DIGIT + 1);
        }

        int[] guess = new int[NUMBERS];
        for (int i = 0; i < NUMBERS; ++i) {
            int value;
            do {
                System.out.print("Enter guess " + (i + 1) + " (0-" + MAX_DIGIT + ") >> ");
                value = input.nextInt();
            } while (value < 0 || value > MAX_DIGIT);
            guess[i] = value;
        }

        int award = computeAward(guess, winning);

        System.out.println("Your guess: " + guess[0] + guess[1] + guess[2]);
        System.out.println("Random number: " + winning[0] + winning[1] + winning[2]);
        System.out.println("You win " + String.format("$%,d", award));
        input.close();
    }

    public static int computeAward(int[] guess, int[] winning) {
        boolean exactOrder = true;
        for (int i = 0; i < NUMBERS; ++i) {
            if (guess[i] != winning[i]) {
                exactOrder = false;
            }
        }
        if (exactOrder) {
            return 1000000;
        }

        boolean[] used = new boolean[NUMBERS];
        int matches = 0;
        for (int i = 0; i < NUMBERS; ++i) {
            for (int j = 0; j < NUMBERS; ++j) {
                if (!used[j] && guess[i] == winning[j]) {
                    used[j] = true;
                    ++matches;
                    break;
                }
            }
        }

        switch (matches) {
            case 3:
                return 1000;
            case 2:
                return 100;
            case 1:
                return 10;
            default:
                return 0;
        }
    }
}