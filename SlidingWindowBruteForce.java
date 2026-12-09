<<<<<<< HEAD
import java.util.Arrays;

public class SlidingWindowBruteForce {
    public static void main(String[] args) {

        int[] times = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;

        int n = times.length;

        if (k <= 0 || k > n) {
            System.out.println("Invalid window size");
            return;
        }

        int[] result = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {

            int max = times[i];

            for (int j = i; j < i + k; j++) {

                if (times[j] > max) {
                    max = times[j];
                }
            }

            result[i] = max;
        }

        System.out.println(Arrays.toString(result));
    }
}

=======
import java.util.Arrays;

public class SlidingWindowBruteForce {
    public static void main(String[] args) {

        int[] times = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;

        int n = times.length;

        if (k <= 0 || k > n) {
            System.out.println("Invalid window size");
            return;
        }

        int[] result = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {

            int max = times[i];

            for (int j = i; j < i + k; j++) {

                if (times[j] > max) {
                    max = times[j];
                }
            }

            result[i] = max;
        }

        System.out.println(Arrays.toString(result));
    }
}

>>>>>>> origin/main
