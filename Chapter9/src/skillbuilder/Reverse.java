package skillbuilder;

public class Reverse {
    public static void main(String[] args) {
        int[] countdown = new int[10];

        // Store the index number in each element (0 through 9)
        for (int i = 0; i < countdown.length; i++) {
            countdown[i] = i;
        }

        // Display title and print elements from index 9 down to 0
        System.out.println("Countdown");
        for (int i = countdown.length - 1; i >= 0; i--) {
            System.out.println(countdown[i]);
        }
    }
    // Jack Nguyen 
}