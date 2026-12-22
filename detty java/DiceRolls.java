import java.util.Random;

public class RollingDice {
    public static void main(String[] args) {
        Random random = new Random();
        int[] frequency = new int[13]; 

        for (int roll = 1; roll <= 36_000_000; roll++) {
            int firstDie = random.nextInt(6)+1;
            int secondDie = random.nextInt(6)+1;
            frequency[firstDie + secondDie]++;
        }

        System.out.printf("%6s%12s%n", "Sum", "Frequency");
        for (int sum = 2; sum < frequency.length; sum++) {
            System.out.printf("%6d%,12d%n",
                sum, frequency[sum]);
        }
    }
}
