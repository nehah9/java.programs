import java.lang.reflect.Constructor;

public class ConstructorExample2 {
    int id;
    String name;
    int age;
    ConstructorExample2(){
        System.out.println("Default Constructor");
    }
     ConstructorExample2(int a){
        id =a;
    }
    ConstructorExample2(int a,String s){
        id=a;
        name =s;
    }
    ConstructorExample2(int a,String s,int n){
        id=a;
        name=s;
        age=n;
     }
    void display(){
        System.out.println("ID: "+id+" Name: "+name+" Age :"+age);
    }
    public static void main(String args[])
    {
        ConstructorExample2 obj1=new ConstructorExample2();
        ConstructorExample2 obj2=new ConstructorExample2(1);
        ConstructorExample2 obj3=new ConstructorExample2(1,"kalu");
        ConstructorExample2 obj4=new ConstructorExample2(1,"kalu",23);
        obj1.display();
        obj2.display();
        obj3.display();
        obj4.display();
    }
}
