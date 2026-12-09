import java.util.Arrays;
import java.util.Scanner;

public class CopyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        int[] copy = Arrays.copyOf(arr, n);

        System.out.println("Copied Array: " + Arrays.toString(copy));
        sc.close();
    }
}
// Time Complexity: O(N)
// Auxiliary Space Complexity: O(N) 
