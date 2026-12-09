<<<<<<< HEAD

public class SecondHighestBruteForce {

    public static void main(String[] args) {

        int[] salary = {45000, 65000, 35000, 90000, 65000, 80000};
        for (int i = 0; i < salary.length - 1; i++) {

            for (int j = 0; j < salary.length - i - 1; j++) {

                if (salary[j] > salary[j + 1]) {

                    int temp = salary[j];
                    salary[j] = salary[j + 1];
                    salary[j + 1] = temp;
                }
            }
        }

        int highest = salary[salary.length - 1];
        int secondHighest = -1;

        for (int i = salary.length - 2; i >= 0; i--) {

            if (salary[i] < highest) {
                secondHighest = salary[i];
                break;
            }
        }

        if (secondHighest != -1) {
            System.out.println("Second Highest Salary: " + secondHighest);
        } else {
            System.out.println("Second highest salary not found");
        }
    }
}

=======

public class SecondHighestBruteForce {

    public static void main(String[] args) {

        int[] salary = {45000, 65000, 35000, 90000, 65000, 80000};
        for (int i = 0; i < salary.length - 1; i++) {

            for (int j = 0; j < salary.length - i - 1; j++) {

                if (salary[j] > salary[j + 1]) {

                    int temp = salary[j];
                    salary[j] = salary[j + 1];
                    salary[j + 1] = temp;
                }
            }
        }

        int highest = salary[salary.length - 1];
        int secondHighest = -1;

        for (int i = salary.length - 2; i >= 0; i--) {

            if (salary[i] < highest) {
                secondHighest = salary[i];
                break;
            }
        }

        if (secondHighest != -1) {
            System.out.println("Second Highest Salary: " + secondHighest);
        } else {
            System.out.println("Second highest salary not found");
        }
    }
}

>>>>>>> origin/main
