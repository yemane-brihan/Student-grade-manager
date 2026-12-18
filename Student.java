
public class Student {

    private int id;
    private String name;
    private double grade;

    public  Student(int id, String name,double grade){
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

    public double getGrade(){
        return  grade;
    }

    public void setName(String name){
this.name =name;
    }

    public void setId(int id){
        this.id =id;
    }

    public void setGrade(double grade){
        this.grade =grade;
    }

    public boolean isEquals(){
        return false;
    }

    public String toString(){
        return  "name: "+ name +" \nGrade:"+ grade + " \nid:"+ id;
    }
}