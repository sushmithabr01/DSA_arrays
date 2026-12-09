public class MissingIDBruteForce {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 5, 6, 7};

        int n = 7;

        for (int i = 1; i <= n; i++) {

            boolean found = false;

            // Search for the number in the array
            for (int j = 0; j < arr.length; j++) {

                if (arr[j] == i) {
                    found = true;
                    break;
                }
            }

            // If number is not found
            if (!found) {
                System.out.println("Missing ID: " + i);
                break;
            }
        }
    }
}

