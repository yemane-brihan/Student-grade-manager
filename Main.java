public class Main {
    public static void main(String[] args) {

        Student student = new Student(1, "Abebe", 90);
        Student student1 = new Student(2, "kebede", 89);
        Student student3 = new Student(3, "Abebe", 100);
        Student student2 = new Student(4, "Abebe", 100);
           Student student4 = new Student(1, "Abebe", 100);
       
        StudentManager studentManager = new StudentManager();

        studentManager.addStudent(student2);
        studentManager.addStudent(student1);
        studentManager.addStudent(student);
        studentManager.addStudent(student3);
         studentManager.addStudent(student4);

        studentManager.sortByGrade();
        

    }
}
