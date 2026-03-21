import java.util.Scanner;

class Week9 {

    // Manual conversion
    public static char[] getChars(String str) {
        char[] arr = new char[str.length()];

        for (int i = 0; i < str.length(); i++) {
            arr[i] = str.charAt(i);
        }

        return arr;
    }

    // Compare two char arrays
    public static boolean compareArrays(char[] a, char[] b) {
        if (a.length != b.length) return false;

        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) return false;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.next();

        char[] manual = getChars(str);
        char[] builtin = str.toCharArray();

        System.out.print("Manual char array: ");
        for (char c : manual) {
            System.out.print(c + " ");
        }

        System.out.print("\nBuilt-in char array: ");
        for (char c : builtin) {
            System.out.print(c + " ");
        }

        boolean result = compareArrays(manual, builtin);

        if (result) {
            System.out.println("\nBoth arrays are equal.");
        } else {
            System.out.println("\nArrays are not equal.");
        }
    }
}