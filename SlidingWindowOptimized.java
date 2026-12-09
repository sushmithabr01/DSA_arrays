<<<<<<< HEAD
import java.util.*;

public class SlidingWindowOptimized {
    public static void main(String[] args) {

        int[] times = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;
        int n = times.length;
        if (k <= 0 || k > n) {
            System.out.println("Invalid window size");
            return;
        }

        int[] result = new int[n - k + 1];

        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {

            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            while (!deque.isEmpty() &&
                   times[deque.peekLast()] <= times[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            if (i >= k - 1) {
                result[i - k + 1] = times[deque.peekFirst()];
            }
        }

        System.out.println(Arrays.toString(result));
    }
}
=======
import java.util.*;

public class SlidingWindowOptimized {
    public static void main(String[] args) {

        int[] times = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;
        int n = times.length;
        if (k <= 0 || k > n) {
            System.out.println("Invalid window size");
            return;
        }

        int[] result = new int[n - k + 1];

        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {

            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            while (!deque.isEmpty() &&
                   times[deque.peekLast()] <= times[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            if (i >= k - 1) {
                result[i - k + 1] = times[deque.peekFirst()];
            }
        }

        System.out.println(Arrays.toString(result));
    }
}
>>>>>>> origin/main
