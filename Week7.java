import java.util.Random;

class week7 {

    // Method to find sum
    public static int getSum(int[] arr) {
        int sum = 0;
        for (int x : arr) {
            sum += x;
        }
        return sum;
    }

    // Method to find mean
    public static double getMean(int[] arr) {
        return (double) getSum(arr) / arr.length;
    }

    // Method to find shortest height
    public static int getShortest(int[] arr) {
        int min = arr[0];
        for (int x : arr) {
            if (x < min) {
                min = x;
            }
        }
        return min;
    }

    // Method to find tallest height
    public static int getTallest(int[] arr) {
        int max = arr[0];
        for (int x : arr) {
            if (x > max) {
                max = x;
            }
        }
        return max;
    }

    public static void main(String[] args) {

        int[] heights = new int[11];
        Random rand = new Random();

        // Generate random heights between 150 and 250
        for (int i = 0; i < heights.length; i++) {
            heights[i] = rand.nextInt(101) + 150; // (0–100) + 150
        }

        // Display heights
        System.out.println("Heights of players:");
        for (int h : heights) {
            System.out.print(h + " ");
        }

        System.out.println("\n\nSum of heights = " + getSum(heights));
        System.out.println("Mean height = " + getMean(heights));
        System.out.println("Shortest height = " + getShortest(heights));
        System.out.println("Tallest height = " + getTallest(heights));
    }
}