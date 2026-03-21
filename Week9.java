import java.util.Scanner;

class Week9 {

    // Create substring manually
    public static String createSubstring(String str, int start, int end) {
        String result = "";

        for (int i = start; i < end; i++) {
            result += str.charAt(i);
        }

        return result;
    }

    // Compare strings using charAt
    public static boolean compareStrings(String s1, String s2) {
        if (s1.length() != s2.length()) return false;

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.next();

        System.out.print("Enter start index: ");
        int start = sc.nextInt();

        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        String manual = createSubstring(str, start, end);
        String builtin = str.substring(start, end);

        System.out.println("Substring using charAt(): " + manual);
        System.out.println("Substring using substring(): " + builtin);

        boolean result = compareStrings(manual, builtin);

        if (result) {
            System.out.println("Both substrings are equal.");
        } else {
            System.out.println("Substrings are not equal.");
        }
    }
}