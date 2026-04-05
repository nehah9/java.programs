import java.util.*;
class Anagram{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter firsts String: ");
        String s1=sc.nextLine();
        System.out.print("Enter second String: ");
        String s2=sc.nextLine();
        //convert to lowercase
        s1=s1.toLowerCase();
        s2=s2.toLowerCase();

        //convert to char array
        char a1[]=s1.toCharArray();
        char a2[]=s2.toCharArray();

        //sort the arrays
        Arrays.sort(a1);
        Arrays.sort(a2);

        if(Arrays.equals(a1,a2))
            System.out.println("Anagram");
        else
            System.out.println("Not Anagram");
    }
}