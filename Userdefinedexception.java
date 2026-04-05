import java.util.Scanner;

class AgeException extends Exception{
    AgeException(String msg){
        super(msg);
    }
}
public class Userdefinedexception {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();

        try{
            if(age<18){
                throw new AgeException("Age is less than 18");
             }
             else{
                System.out.println("Age is valid");
             }
            }
        catch(AgeException e){
            System.out.println(e.getMessage());
        }
    }

    }