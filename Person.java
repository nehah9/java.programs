import java.util.Scanner;
class Person{
    String name;
    int age;
    String degree;
    String college;
    //method 1-->personaldetails
    void personal(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
    //method 2 qualification details
    void qualification(){
        System.out.println("Degree: "+degree);
        System.out.println("College: "+college);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Person p=new Person();
        System.out.print("Enter Name: ");
        p.name=sc.nextLine();
        System.out.print("Enter Age: ");
        p.age=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Degree: ");
        p.degree=sc.nextLine();
        System.out.print("Enter College: ");
        p.college=sc.nextLine();
        //display details
        p.personal();
        p.qualification();
    }
}