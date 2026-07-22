import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] students = new String[5];
        double[][] grades = new double[5][3];

        System.out.println("--- Enter Data ---");
        for (int i = 0; i < 5; i++) {
            System.out.print("Name of student " + (i + 1) + ": ");
            students[i] = input.nextLine();

            for (int j = 0; j < 3; j++) {
                do {
                    System.out.print("Grade for Subject " + (j + 1) + ": ");
                    grades[i][j] = input.nextDouble();
                    if (grades[i][j] < 0 || grades[i][j] > 100) {
                        System.out.println("Invalid grade.");
                    }
                } while (grades[i][j] < 0 || grades[i][j] > 100);
            }
            input.nextLine();
        }

        int choice;
        do {
            System.out.println("--- Main Menu ---");
            System.out.println("1. Show All Students names.");
            System.out.println("2. Show all Students grades in each subject.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    for (String name : students) {
                        System.out.println("- " + name);
                    }
                    break;

                case 2:
                    System.out.println("--- Grades Report ---");
                    for (int i = 0; i < 5; i++) {

                        System.out.println(students[i] + ": " +
                                grades[i][0] + " (" + getLetterGrade(grades[i][0]) + ") | " +
                                grades[i][1] + " (" + getLetterGrade(grades[i][1]) + ") | " +
                                grades[i][2] + " (" + getLetterGrade(grades[i][2]) + ")");
                    }

                    System.out.println("\n--- Subjects Statistics (Bonus) ---");
                    for (int j = 0; j < 3; j++) {
                        double sum = 0;
                        double max = -1;
                        for (int i = 0; i < 5; i++) {
                            sum += grades[i][j];
                            if (grades[i][j] > max) {
                                max = grades[i][j];
                            }
                        }
                        double average = sum / 5;
                        System.out.println("Subject " + (j + 1) + " -> Average: " + average + " | Highest Grade: " + max);
                    }
                    break;

                case 3:
                    System.out.print("Enter name: ");
                    String search = input.nextLine();
                    for (int i = 0; i < 5; i++) {
                        if (students[i].equalsIgnoreCase(search)) {
                            System.out.println("Grades: " + grades[i][0] + " | " + grades[i][1] + " | " + grades[i][2]);
                        }
                    }
                    break;

                case 4:
                    int passed = 0;
                    for (int i = 0; i < 5; i++) {
                        if (grades[i][0] >= 50 && grades[i][1] >= 50 && grades[i][2] >= 50) {
                            passed++;
                        }
                    }
                    System.out.println("Passed Students: " + passed);
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        input.close();
    }

    public static String getLetterGrade(double grade) {
        if (grade >= 85) return "A";
        if (grade >= 75) return "B";
        if (grade >= 65) return "C";
        if (grade >= 50) return "D";
        return "F";
    }
}