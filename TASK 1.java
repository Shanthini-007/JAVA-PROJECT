
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        String name[] = new String[n];
        int marks[] = new int[n];

        int total = 0;

        for (int i = 0; i < n; i++) {

            System.out.print("Enter student name: ");
            name[i] = sc.next();

            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();

            total = total + marks[i];
        }

        int highest = marks[0];
        int lowest = marks[0];

        for (int i = 0; i < n; i++) {

            if (marks[i] > highest) {
                highest = marks[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        double average = (double) total / n;

        System.out.println("\nSTUDENT GRADE REPORT");

        for (int i = 0; i < n; i++) {
            System.out.println(name[i] + " : " + marks[i]);
        }

        System.out.printf("Average: %.2f%n", average);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);

        sc.close();
    }
}
