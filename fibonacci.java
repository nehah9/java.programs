import java.util.Scanner;
public class fibonacci {
    static int fib(int n){
        if(n==0) return 0;
        if(n==1) return 1;
        return fib(n-1)+fib(n-2);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int N=sc.nextInt();
        int i=0,sum=0;
        while(true){
            int f=fib(i);
            if(f>N)
                break;
            if(f%2==0)
                sum+=f;
            i++;
        }
        System.out.println("Sum of all even nunmbers: "+sum);
    }
}
