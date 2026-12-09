import java.util.HashSet;

public class DuplicateOptimized {

    public static void main(String[] args) {

        int[] arr = {101, 205, 301, 205, 405, 101, 501};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : arr) {

            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        System.out.println("Duplicate IDs: " + duplicates);
    }
}
