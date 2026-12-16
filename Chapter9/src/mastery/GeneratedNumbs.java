package mastery;

public class GeneratedNumbs {
    public static void main(String[] args) {
        int[] generated = new int[101];

        for (int i = 0; i < generated.length; i++) {
            int tens = i / 10;
            int ones = i % 10;
            generated[i] = i + tens + ones;
        }

        System.out.println("Index\tGenerated Number");
        for (int i = 0; i < generated.length; i++) {
            System.out.println(i + "\t" + generated[i]);
        }
    }
}