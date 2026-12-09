<<<<<<< HEAD
public class MajorityOptimized {
    public static void main(String[] args) {

        int[] votes = {2, 2, 1, 2, 3, 2, 2};

        int n = votes.length;

        int candidate = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (count == 0) {
                candidate = votes[i];
            }

            if (votes[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        int frequency = 0;

        for (int i = 0; i < n; i++) {

            if (votes[i] == candidate) {
                frequency++;
            }
        }
        if (frequency > n / 2) {
            System.out.println("Majority Candidate: " + candidate);
        } else {
            System.out.println("No Majority Candidate");
        }
    }
}

=======
public class MajorityOptimized {
    public static void main(String[] args) {

        int[] votes = {2, 2, 1, 2, 3, 2, 2};

        int n = votes.length;

        int candidate = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (count == 0) {
                candidate = votes[i];
            }

            if (votes[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        int frequency = 0;

        for (int i = 0; i < n; i++) {

            if (votes[i] == candidate) {
                frequency++;
            }
        }
        if (frequency > n / 2) {
            System.out.println("Majority Candidate: " + candidate);
        } else {
            System.out.println("No Majority Candidate");
        }
    }
}

>>>>>>> origin/main
