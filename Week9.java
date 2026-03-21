import java.util.Scanner;

class Week9 {

    // Method to find length without using length()
    public static int findLength(String str) {
        int count = 0;

        try {
            while (true) {
                str.charAt(count); // keep accessing
                count++;
            }
        } catch (Exception e) {
            // when index goes out of bounds
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.next();

        int manualLength = findLength(str);
        int actualLength = str.length();

        System.out.println("Length (without length method) = " + manualLength);
        System.out.println("Length (using length method) = " + actualLength);
    }
}