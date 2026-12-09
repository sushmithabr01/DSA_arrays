<<<<<<< HEAD
import java.util.Arrays;

public class ProductBruteForce {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int n = arr.length;
        long[] result = new long[n];

        for (int i = 0; i < n; i++) {

            long product = 1;

            for (int j = 0; j < n; j++) {

                if (i != j) {
                    product = product * arr[j];
                }
            }

            result[i] = product;
        }

        System.out.println(Arrays.toString(result));
    }
}
=======
import java.util.Arrays;

public class ProductBruteForce {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int n = arr.length;
        long[] result = new long[n];

        for (int i = 0; i < n; i++) {

            long product = 1;

            for (int j = 0; j < n; j++) {

                if (i != j) {
                    product = product * arr[j];
                }
            }

            result[i] = product;
        }

        System.out.println(Arrays.toString(result));
    }
}
>>>>>>> origin/main
