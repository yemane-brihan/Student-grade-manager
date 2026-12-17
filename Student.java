
public class Student {

    private int id;
    private String name;
    private int grade;

    public  Student(int id, String name,int grade){
        this.name =name;
        this.id = id;
        this.grade =grade;
    }

    public String getName(){
        return  name;
    }

    public int getId(){
        return  id;
    }

    public int getGrade(){
        return  grade;
    }

    public void setName(String name){
this.name =name;
    }

    public void setId(int id){
        this.id =id;
    }

    public void setGrade(int grade){
        this.grade =grade;
    }

    public boolean isEquals(){
        return false;
    }

    public String toString(){
        return  "name: "+ name +" grage:"+ grade + " id:"+ id;
    }
}