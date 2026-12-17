import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeSet;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                System.out.println("Duplicate found");
                return;
            }

        }
        students.add(student);
    }

    public void removeStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(id);
            }
        }
    }

    public String searchById(String name) {
        for (Student s : students) {
            if (s.getName().contains(name)) {
                return name;
            } else {
                return null;
            }

        }
        return null;
    }

    public void displatStudents() {
        for (Student s : students)
            System.out.println(s);
    }

    public void sortByGrade() {
        Comparator<Student> byGrade = Comparator.comparingInt(Student::getGrade)
                .reversed()
                .thenComparing(Student::getId);
        // Comparator<Student> byGrade = new Comparator<Student>() {
        // @Override
        // public int compare(Student s1, Student s2) {
        // return Integer.compare(s2.getGrade(), s1.getGrade());
        // }

        // };
        int count = 0;

        TreeSet<Student> sortedStudents = new TreeSet<>(byGrade);
        sortedStudents.addAll(students);
        for (Student s : sortedStudents)
            System.out.println(s);
        System.out.println("===================");
        for (Student s : sortedStudents) {
            displayTopthree(s);
            count++;
            if (count >= 3)
                break;
        }

    }

    public void displayTopthree(Student student) {
        System.out.println(student);
    }

}
