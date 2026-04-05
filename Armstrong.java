import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int num=sc.nextInt();
        int sum=0;
        int original=num;
        while(num>0){
            int digit=num%10;
            sum+=digit*digit*digit;
            num/=10;
        }
        if(sum==original)
            System.out.println(original +" is a Armstrong Number");
        else
            System.out.println(original +" is not a Armstrong Number");
    }
}
