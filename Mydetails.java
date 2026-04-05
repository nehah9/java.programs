import java.util.Scanner;
class Mydetails{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String n=sc.nextLine();
    int r=sc.nextInt();
    char s=sc.next().charAt(0);
    float m=sc.nextFloat();
    System.out.println("Name: "+n);
    System.out.println("Roll No: "+r);
    System.out.println("Section: "+s);
    System.out.println("Marks: "+m);
    }
}