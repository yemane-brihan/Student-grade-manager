import java.util.Scanner;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    Student student;
    StudentManager studentManager = new StudentManager();

    public void displayInfo() {
        System.out.println("===================");
        System.out.println("STUDENT GRADE MANAGER");
        System.out.println("===================");

        System.out.println("1. Add Student");
        System.out.println("2. Remove Student by Id");
        System.out.println("3. Search Student by Name");
        System.out.println("4. Display All Students");
        System.out.println("5. Sort Student By Grade");
        System.out.println("6. Dispaly Top 3 Students");
        System.out.println("7. Calculate Median");
        System.out.println("8. Exit");
        System.out.println();
        System.out.println("===================");
        System.out.println("");
        System.out.println("Enter your choice:");
    }

    public void start() {
        int choice = 0;
        while (choice != 8) {
            displayInfo();
            choice = scanner.nextInt();
            controlChoice(choice);
        }

    }

    public void controlChoice(int choice) {
        switch (choice) {
            case 1:
                addStudentInfo();

                break;
            case 2:
                removeStudentByIdInput();
                break;
            case 3:
                searchByNameInput();
                break;
            case 4:
                displatStudentsInfo();
                break;
            case 5:
                displaySortStudents();
                break;
            case 6:
                displayTopThreeStudents();
                break;
            case 7:
                calculateMedianGrade();
                break;
            case 8:
                System.out.println("Thanks");

            default:
                break;
        }

    }

    public void addStudentInfo() {
        System.out.println("Enter Name");
        scanner.nextLine();
        String name = scanner.nextLine();
        System.out.println("Enter id");
        int id = scanner.nextInt();
        System.out.println("Enter grade");
        double grade = scanner.nextDouble();
        student = new Student(id, name, grade);
        studentManager.addStudent(student);

    }

    public void removeStudentByIdInput() {
        System.out.println("Enter id to remove");
        int id = scanner.nextInt();
        studentManager.removeStudentById(id);
    }

    public void searchByNameInput() {
        scanner.nextLine();
        System.out.println("Enter name:");
        String name = scanner.nextLine();
        if (studentManager.searchByName(name) != null)
            System.out.println(studentManager.searchByName(name));
        else
            System.out.println("Not found.");
    }

    public void displatStudentsInfo() {
        studentManager.displayStudents();
    }

    public void displaySortStudents() {
        studentManager.displaySortedStudents();
    }

    public void displayTopThreeStudents() {
        studentManager.displayTopThree();
    }

    public void calculateMedianGrade() {
        studentManager.calculateMedian();
    }
}
