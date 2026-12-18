import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeSet;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();
    ArrayList<Student> topTheeStudents = new ArrayList<>();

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
            addTopthree(s);
            count++;
            if (count >= 3)
                break;
        }

    }

    public void addTopthree(Student student) {
        topTheeStudents.add(student);
    }

    public void displayToThee() {
        for (Student s : topTheeStudents) {
            System.out.println(s);
        }
    }

    public void calculateMedian() {

        double median = 0;
        if (students.size() == 0) {
            return;
        } else {

            if (students.size() % 2 == 0) {
                int getfirst = students.size() / 2;
                int getSecond = students.size() / 2 - 1;

                double one = students.get(getfirst).getGrade();
                double two = students.get(getSecond).getGrade();

                median = (one + two) / 2;
                System.out.println("Median:" + median);

            }

            else {
                int one = (students.size()) / 2;
                one -= 1;
                median = students.get(one).getGrade();
            }
        }

    }

    

}
