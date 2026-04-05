import java.util.Scanner;
class Array2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();//input
        char c[]=new char[n]; //array declaration
        for(int i=0;i<c.length;i++){
            c[i]=sc.next().charAt(0);
        }
        for(char a:c){
            System.out.println(a);
        }
        sc.close();
    }
}