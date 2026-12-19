import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();
    ArrayList<Student> topTheeStudents = new ArrayList<>();
    TreeSet<Student> sortedStudents = new TreeSet<>();
    ArrayList<Student> sortedList = new ArrayList<>();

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
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getId() == id) {
                iterator.remove();// remove student id have an bug it removes the id not the object
                sortByGrade();
                break;
            }
        }
    }

    public Student searchByName(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;

            }

        }
        return null;
    }

    public void displayStudents() {
        for (Student s : students) {
            if (s != null) {
                System.out.println(s);
            }

        }

    }

    public void sortByGrade() {
        Comparator<Student> byGrade = Comparator.comparingDouble(
                Student::getGrade)
                .reversed()
                .thenComparing(Student::getId);

        sortedStudents = new TreeSet<>(byGrade);
        sortedStudents.addAll(students);
        sortedList = new ArrayList<>(sortedStudents);
        sortTopThreeStudents();

       

    }
     
    public void sortTopThreeStudents(){
       topTheeStudents.clear();
        int count = 0;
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

    public void displayTopThree() {
        sortByGrade();
        for (Student s : topTheeStudents) {
            System.out.println(s);
        }
    }

      public void displaySortedStudents() {
        sortByGrade();
        for (Student s : sortedStudents)
            System.out.println(s);
        System.out.println("===================");
    }

    public void calculateMedian() {
        sortByGrade();

        double median = 0;
        if (sortedList.size() == 0) {
          System.out.println("No sorted student found.");
            return;
        } else {

            if (sortedList.size() % 2 == 0) {
                int getfirst = sortedList.size() / 2;
                int getSecond = sortedList.size() / 2 - 1;

                double one = sortedList.get(getfirst).getGrade();
                double two = sortedList.get(getSecond).getGrade();

                median = (one + two) / 2;
                

            }

            else {
                int one = (sortedList.size()) / 2;
                median = sortedList.get(one).getGrade();
            }
        }
        System.out.println("Median:" + median);
   

    }

}
