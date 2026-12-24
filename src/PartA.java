import java.util.Arrays;

public class PartA {

    static double calculateBill(int units) {
        if (units <= 100) {
            return 0.0;
        } else if (units <= 200) {
            return (units - 100) * 2.25;
        } else if (units <= 400) {
            return (100 * 2.25) + (units - 200) * 4.50;
        } else {
            return (100 * 2.25) + (200 * 4.50) + (units - 400) * 6.00;
        }
    }

    public static void main(String[] args) {
        int[] readings = {80, 150, 350, 500, -20};
        for (int units : readings) {
            if (units < 0) {
                System.out.println(units + " units -> Invalid reading");
            } else {
                System.out.println(units + " units -> Rs " + calculateBill(units));
            }
        }

        System.out.println();

        int[] marks = {72, 45, 91, 60, 88, 35, 77};
        int highest = marks[0];
        int lowest = marks[0];
        int sum = 0;

        for (int m : marks) {
            if (m > highest) highest = m;
            if (m < lowest) lowest = m;
            sum += m;
        }

        double avg = (double) sum / marks.length;

        int aboveAvg = 0;
        for (int m : marks) {
            if (m > avg) aboveAvg++;
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (int m : marks) {
            if (m > max) {
                secondMax = max;
                max = m;
            } else if (m > secondMax && m != max) {
                secondMax = m;
            }
        }

        for (int i = 0; i < marks.length / 2; i++) {
            int temp = marks[i];
            marks[i] = marks[marks.length - 1 - i];
            marks[marks.length - 1 - i] = temp;
        }

        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.printf("Average: %.2f%n", avg);
        System.out.println("Above average: " + aboveAvg);
        System.out.println("Second highest: " + secondMax);
        System.out.println("Reversed: " + Arrays.toString(marks));
    }
}