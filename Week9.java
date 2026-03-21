import java.util.Scanner;

class Week9 {

    // Method to find length without using length()
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {}
        return count;
    }

    // Method to split manually
    public static String[] manualSplit(String str) {
        int len = findLength(str);

        // Count words (spaces + 1)
        int wordCount = 1;
        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == ' ') {
                wordCount++;
            }
        }

        String[] words = new String[wordCount];

        int start = 0, index = 0;

        for (int i = 0; i <= len; i++) {
            if (i == len || str.charAt(i) == ' ') {
                String word = "";

                for (int j = start; j < i; j++) {
                    word += str.charAt(j);
                }

                words[index++] = word;
                start = i + 1;
            }
        }

        return words;
    }

    // Compare two string arrays
    public static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length) return false;

        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) return false;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] manual = manualSplit(text);
        String[] builtin = text.split(" ");

        System.out.println("\nManual Split:");
        for (String w : manual) {
            System.out.println(w);
        }

        System.out.println("\nBuilt-in Split:");
        for (String w : builtin) {
            System.out.println(w);
        }

        boolean result = compareArrays(manual, builtin);

        if (result) {
            System.out.println("\nBoth methods give the same result.");
        } else {
            System.out.println("\nResults are different.");
        }
    }
}