import java.util.Scanner;
class Reading{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your input");
        byte b=sc.nextByte();
        int n=sc.nextInt();
        String s1=sc.next();
        sc.nextLine();
        short s=sc.nextShort();
        long l=sc.nextLong();
        char c=sc.next().charAt(0);
        System.out.println("Byte :"+b);
        System.out.println("Int :"+n);
        System.out.println("String :"+s1);
        System.out.println("Short: "+s);
        System.out.println("Long :"+l);
        System.out.println("Char :"+c);
    }
}
