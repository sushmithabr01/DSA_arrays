import java.util.Scanner;

public class LargestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }

        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            if (num > largest)
                largest = num;
        }

        System.out.println("Largest = " + largest);
        sc.close();
    }
}
// Time Complexity: O(N)
// Auxiliary Space Complexity: O(1)
// Note: No array is needed; maximum is tracked while reading.
