import java.util.Scanner;

public class ArrayAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }

        long sum = 0;
        for (int i = 0; i < n; i++)
            sum += sc.nextInt();

        System.out.println("Average = " + (double) sum / n);
        sc.close();
    }
}
// Time Complexity: O(N)
// Auxiliary Space Complexity: O(1)

