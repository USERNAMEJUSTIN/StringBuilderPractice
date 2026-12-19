import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        int choice = 0;
        while (choice != 2) {
            String[] names = new String[3];
            int[] ages = new int[3];
            int[] grades = new int[3];
            for (int i = 0; i < 3; i++) {
                System.out.print("Enter name of student " + (i + 1) + ": ");
                names[i] = Scanner();
                System.out.print("Enter age: ");
                ages[i] = ScannerI();
                while (true) {
                    System.out.print("Enter grade (0-100): ");
                    int grade = ScannerI();
                    if (grade >= 0 && grade <= 100) {
                        grades[i] = grade;
                        break;
                    }
                    System.out.println("Invalid grade");
                }
            }
            int sum = 0;
            for (int grade : grades) {
                sum += grade;
            }
            double average = (double) sum / grades.length;
            StringBuilder report = new StringBuilder();
            report.append("===== STUDENT REPORT =====\n");
            for (int i = 0; i < 3; i++) {
                report.append(i + 1).append(". ").append(names[i])
                        .append(" | Age: ").append(ages[i])
                        .append(" | Grade: ").append(grades[i]).append("\n");
            }
            report.append("\nAverage grade: ")
                    .append((average));
            System.out.println(report.toString());

            System.out.println("Do you want to continue? Yes - 1, No - 2");
            choice = ScannerI();
        }
    }
    public static int ScannerI() {
        Scanner input = new Scanner(System.in);
        return input.nextInt();
    }

    public static String Scanner() {
        Scanner input = new Scanner(System.in);
        return input.nextLine();
    }
}
