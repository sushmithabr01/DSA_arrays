<<<<<<< HEAD
import java.util.HashSet;

public class ConsecutiveOptimized {
    public static void main(String[] args) {

        int[] days = {100, 4, 200, 1, 3, 2, 5};

        HashSet<Integer> set = new HashSet<>();
        for (int num : days) {
            set.add(num);
        }

        int longest = 0;
        int bestStart = 0;

        for (int num : set) {

            if (!set.contains(num - 1)) {

                int current = num;
                int count = 1;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }
                if (count > longest) {
                    longest = count;
                    bestStart = num;
                }
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < longest; i++) {
            System.out.print(bestStart + i);
            if (i < longest - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("Length: " + longest);
    }
}
=======
import java.util.HashSet;

public class ConsecutiveOptimized {
    public static void main(String[] args) {

        int[] days = {100, 4, 200, 1, 3, 2, 5};

        HashSet<Integer> set = new HashSet<>();
        for (int num : days) {
            set.add(num);
        }

        int longest = 0;
        int bestStart = 0;

        for (int num : set) {

            if (!set.contains(num - 1)) {

                int current = num;
                int count = 1;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }
                if (count > longest) {
                    longest = count;
                    bestStart = num;
                }
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < longest; i++) {
            System.out.print(bestStart + i);
            if (i < longest - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("Length: " + longest);
    }
}
>>>>>>> origin/main
