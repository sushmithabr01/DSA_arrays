<<<<<<< HEAD

import java.util.Arrays;

public class PlatformsOptimized {
    public static void main(String[] args) {

        int[] arrival = {900, 940, 950, 1100, 1500, 1800};
        int[] departure = {910, 1200, 1120, 1130, 1900, 2000};

        int n = arrival.length;
        Arrays.sort(arrival);
        Arrays.sort(departure);

        int i = 0;
        int j = 0;

        int platforms = 0;
        int maxPlatforms = 0;

        while (i < n && j < n) {

            if (arrival[i] < departure[j]) {

                platforms++;

                if (platforms > maxPlatforms) {
                    maxPlatforms = platforms;
                }

                i++;

            } else {

                platforms--;
                j++;
            }
        }

        System.out.println(
            "Minimum Platforms Required: " + maxPlatforms
        );
    }
}

=======

import java.util.Arrays;

public class PlatformsOptimized {
    public static void main(String[] args) {

        int[] arrival = {900, 940, 950, 1100, 1500, 1800};
        int[] departure = {910, 1200, 1120, 1130, 1900, 2000};

        int n = arrival.length;
        Arrays.sort(arrival);
        Arrays.sort(departure);

        int i = 0;
        int j = 0;

        int platforms = 0;
        int maxPlatforms = 0;

        while (i < n && j < n) {

            if (arrival[i] < departure[j]) {

                platforms++;

                if (platforms > maxPlatforms) {
                    maxPlatforms = platforms;
                }

                i++;

            } else {

                platforms--;
                j++;
            }
        }

        System.out.println(
            "Minimum Platforms Required: " + maxPlatforms
        );
    }
}

>>>>>>> origin/main
