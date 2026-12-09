<<<<<<< HEAD
import java.util.Arrays;

public class MaximumProfitBruteForce {

    public static void main(String[] args) {

        int[] arr = {-5, 2, 3, -1, 4, -8, 6};

        int maxSum = Integer.MIN_VALUE;

        int start = 0;
        int end = 0;

        for (int i = 0; i < arr.length; i++) {

            int currentSum = 0;

            for (int j = i; j < arr.length; j++) {

                currentSum += arr[j];

                if (currentSum > maxSum) {

                    maxSum = currentSum;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Maximum Profit: " + maxSum);

        System.out.println("Subarray: " +
            Arrays.toString(Arrays.copyOfRange(arr, start, end + 1)));
    }
}

=======
import java.util.Arrays;

public class MaximumProfitBruteForce {

    public static void main(String[] args) {

        int[] arr = {-5, 2, 3, -1, 4, -8, 6};

        int maxSum = Integer.MIN_VALUE;

        int start = 0;
        int end = 0;

        for (int i = 0; i < arr.length; i++) {

            int currentSum = 0;

            for (int j = i; j < arr.length; j++) {

                currentSum += arr[j];

                if (currentSum > maxSum) {

                    maxSum = currentSum;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Maximum Profit: " + maxSum);

        System.out.println("Subarray: " +
            Arrays.toString(Arrays.copyOfRange(arr, start, end + 1)));
    }
}

>>>>>>> origin/main
