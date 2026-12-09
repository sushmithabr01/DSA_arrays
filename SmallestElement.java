import java.util.Scanner;

public class SmallestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }

        int smallest = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            if (num < smallest)
                smallest = num;
        }

        System.out.println("Smallest = " + smallest);
        sc.close();
    }
}
// Time Complexity: O(N)
// Auxiliary Space Complexity: O(1)

