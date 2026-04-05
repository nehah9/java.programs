import java.util.Scanner;
public class Pangram {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s=sc.nextLine();
        s=s.toLowerCase();
        boolean ispangram=true;
        for(char ch='a';ch<='z';ch++){
            if(s.indexOf(ch)==-1)
            ispangram=false;
            break;
        }
        if(ispangram)
            System.out.println("Pangram");
        else
            System.out.println("Not Pangram");
    }
}
