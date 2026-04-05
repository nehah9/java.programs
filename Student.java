public class Student {
    int id;
    String name;
    //default constructor
    Student() {
        id=0;
        name="Unknown";
    }
    //parameterised constructor
    Student(int i,String n){
        id=i;
        name=n;
    }
    void display(){
        System.out.println("ID: "+id+" Name: "+name);
    }
    public static void main(String[] args){
        Student s1=new Student();
        Student s2=new Student(1,"kalyani");
        s1.display();
        s2.display();
    }
}
