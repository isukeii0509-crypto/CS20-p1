package skillbuilder;

import java.util.Scanner;

public class CountLetters {
    public static void main(String[] args) {
        final int low = 'A';
        final int high = 'Z';
        int[] letterCounts = new int[high - low + 1];
        Scanner input = new Scanner(System.in);
        String phrase;
        char[] phraseLetters;
        int offset;

        System.out.print("Enter a phrase: ");
        phrase = input.nextLine();

        phrase = phrase.toUpperCase();
        phraseLetters = phrase.toCharArray();

        
        for (int letter = 0; letter < phraseLetters.length; letter++) {
            if (phraseLetters[letter] >= low && phraseLetters[letter] <= high) {
                offset = phraseLetters[letter] - low;
                letterCounts[offset] += 1;
            }
        }
        for (int i = low; i <= high; i++) {
            System.out.println((char)i + ": " + letterCounts[i - low]);
        }
        // Jack Nguyen

    }
}