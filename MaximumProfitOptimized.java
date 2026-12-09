<<<<<<< HEAD
import java.util.Arrays;

public class MaximumProfitOptimized {

    public static void main(String[] args) {

        int[] arr = {-5, 2, 3, -1, 4, -8, 6};

        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;

        int start = 0;
        int end = 0;
        int tempStart = 0;

        for (int i = 0; i < arr.length; i++) {

            currentSum += arr[i];

            if (currentSum > maxSum) {

                maxSum = currentSum;
                start = tempStart;
                end = i;
            }

            if (currentSum < 0) {

                currentSum = 0;
                tempStart = i + 1;
            }
        }

        System.out.println("Maximum Profit: " + maxSum);

        System.out.println("Subarray: " +
            Arrays.toString(Arrays.copyOfRange(arr, start, end + 1)));
    }
}

=======
import java.util.Arrays;

public class MaximumProfitOptimized {

    public static void main(String[] args) {

        int[] arr = {-5, 2, 3, -1, 4, -8, 6};

        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;

        int start = 0;
        int end = 0;
        int tempStart = 0;

        for (int i = 0; i < arr.length; i++) {

            currentSum += arr[i];

            if (currentSum > maxSum) {

                maxSum = currentSum;
                start = tempStart;
                end = i;
            }

            if (currentSum < 0) {

                currentSum = 0;
                tempStart = i + 1;
            }
        }

        System.out.println("Maximum Profit: " + maxSum);

        System.out.println("Subarray: " +
            Arrays.toString(Arrays.copyOfRange(arr, start, end + 1)));
    }
}

>>>>>>> origin/main
