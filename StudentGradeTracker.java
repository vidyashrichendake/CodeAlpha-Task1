import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();
        scanner.nextLine(); 

        for (int s = 1; s <= numStudents; s++) {
            System.out.print("\nEnter name of student " + s + ": ");
            String name = scanner.nextLine();

            System.out.print("How many grades  :");
            int numGrades = scanner.nextInt();

            ArrayList<Integer> grades = new ArrayList<>();

            for (int i = 1; i <= numGrades; i++) {
                System.out.print("Enter grade " + i + ": ");
                int grade = scanner.nextInt();
                grades.add(grade);
            }
            scanner.nextLine(); 

           
            int sum = 0;
            int highest = grades.get(0);
            int lowest = grades.get(0);

            for (int g : grades) {
                sum += g;
                if (g > highest) highest = g;
                if (g < lowest) lowest = g;
            }

            double average = (double) sum / grades.size();
            System.out.println("\n--- Student Summary ---");
            System.out.println("Name: " + name);
            System.out.println("Grades: " + grades);
            System.out.printf("Average: %.2f\n", average);
            System.out.println("Highest: " + highest);
            System.out.println("Lowest: " + lowest);
            System.out.println("-------------------------");
        }

        scanner.close();
    }
}
