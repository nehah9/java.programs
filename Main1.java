class Student{
    //properties
    String name;
    int rollno;
    String branch;
    //methods
    void canWrite(){
        System.out.println("A student can write");
    }
    void canRead(){
        System.out.println("Student can read");
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Roll no: "+rollno);
        System.out.println("Branch: "+branch);
    }
}

public class Main1 {
    public static void main(String[] args){
    Student obj1=new Student();
    obj1.name="kalyani";
    obj1.rollno=44;
    obj1.branch="AIML";
    obj1.canWrite();
    obj1.canRead();
    obj1.display();

    }
}
