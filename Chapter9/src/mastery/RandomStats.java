package mastery;

import java.util.Random;

public class RandomStats {
    public static void main(String[] args) {
        int[] counts = new int[10];
        Random rand = new Random();

        for (int i = 0; i < 500; i++) {
            int num = rand.nextInt(10);
            counts[num]++;
        }

        System.out.println("Number\tOccurrences");
        for (int i = 0; i < counts.length; i++) {
            System.out.println(i + "\t" + counts[i]);
        }
    }
}