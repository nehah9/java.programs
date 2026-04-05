import java.util.Scanner;
public class Duplicates {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter Array size: ");
        int n=sc.nextInt();
        System.out.print("Enter Array Elements: ");
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //logic
        for(int i=0;i<n;i++){
            boolean isdup=false;
            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    isdup=true;
                    break;
                }
            }
            if(!isdup)
                System.out.print(arr[i]+" ");
        }
    }
}
