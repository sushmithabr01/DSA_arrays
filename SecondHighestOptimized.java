<<<<<<< HEAD

public class SecondHighestOptimized {

    public static void main(String[] args) {

        int[] salary = {45000, 65000, 35000, 90000, 65000, 80000};

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int i = 0; i < salary.length; i++) {

            if (salary[i] > highest) {

                secondHighest = highest;
                highest = salary[i];

            } else if (salary[i] < highest &&
                       salary[i] > secondHighest) {

                secondHighest = salary[i];
            }
        }

        if (secondHighest == Integer.MIN_VALUE) {
            System.out.println("Second highest salary not found");
        } else {
            System.out.println("Second Highest Salary: " + secondHighest);
        }
    }
}
=======

public class SecondHighestOptimized {

    public static void main(String[] args) {

        int[] salary = {45000, 65000, 35000, 90000, 65000, 80000};

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int i = 0; i < salary.length; i++) {

            if (salary[i] > highest) {

                secondHighest = highest;
                highest = salary[i];

            } else if (salary[i] < highest &&
                       salary[i] > secondHighest) {

                secondHighest = salary[i];
            }
        }

        if (secondHighest == Integer.MIN_VALUE) {
            System.out.println("Second highest salary not found");
        } else {
            System.out.println("Second Highest Salary: " + secondHighest);
        }
    }
}
>>>>>>> origin/main
