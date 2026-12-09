<<<<<<< HEAD
public class ConsecutiveBruteForce {
    public static void main(String[] args) {

        int[] days = {100, 4, 200, 1, 3, 2, 5};

        int n = days.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (days[j] > days[j + 1]) {

                    int temp = days[j];
                    days[j] = days[j + 1];
                    days[j + 1] = temp;
                }
            }
        }

        int longest = 1;
        int count = 1;
        int start = days[0];
        int bestStart = days[0];

        for (int i = 1; i < n; i++) {

            if (days[i] == days[i - 1]) {
                continue;
            }
            if (days[i] == days[i - 1] + 1) {
                count++;
            } else {
                count = 1;
                start = days[i];
            }

            if (count > longest) {
                longest = count;
                bestStart = start;
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < longest; i++) {
            System.out.print((bestStart + i));

            if (i < longest - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("Length: " + longest);
    }
}
=======
public class ConsecutiveBruteForce {
    public static void main(String[] args) {

        int[] days = {100, 4, 200, 1, 3, 2, 5};

        int n = days.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (days[j] > days[j + 1]) {

                    int temp = days[j];
                    days[j] = days[j + 1];
                    days[j + 1] = temp;
                }
            }
        }

        int longest = 1;
        int count = 1;
        int start = days[0];
        int bestStart = days[0];

        for (int i = 1; i < n; i++) {

            if (days[i] == days[i - 1]) {
                continue;
            }
            if (days[i] == days[i - 1] + 1) {
                count++;
            } else {
                count = 1;
                start = days[i];
            }

            if (count > longest) {
                longest = count;
                bestStart = start;
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < longest; i++) {
            System.out.print((bestStart + i));

            if (i < longest - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("Length: " + longest);
    }
}
>>>>>>> origin/main
