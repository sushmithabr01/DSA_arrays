<<<<<<< HEAD
public class MajorityBruteForce {
    public static void main(String[] args) {

        int[] votes = {2, 2, 1, 2, 3, 2, 2};

        int n = votes.length;
        int majority = -1;
        for (int i = 0; i < n; i++) {

            int count = 0;
            for (int j = 0; j < n; j++) {
                if (votes[i] == votes[j]) {
                    count++;
                }
            }

            if (count > n / 2) {
                majority = votes[i];
                break;
            }
        }

        if (majority != -1) {
            System.out.println("Majority Candidate: " + majority);
        } else {
            System.out.println("No Majority Candidate");
        }
    }
}

=======
public class MajorityBruteForce {
    public static void main(String[] args) {

        int[] votes = {2, 2, 1, 2, 3, 2, 2};

        int n = votes.length;
        int majority = -1;
        for (int i = 0; i < n; i++) {

            int count = 0;
            for (int j = 0; j < n; j++) {
                if (votes[i] == votes[j]) {
                    count++;
                }
            }

            if (count > n / 2) {
                majority = votes[i];
                break;
            }
        }

        if (majority != -1) {
            System.out.println("Majority Candidate: " + majority);
        } else {
            System.out.println("No Majority Candidate");
        }
    }
}

>>>>>>> origin/main
