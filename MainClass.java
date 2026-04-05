public class MainClass {
    public static int add(int... a){
        int sum =0;
        for(int num:a){
            sum+=num;
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(add(1,2));
        System.out.println(add(1,2,3));
        System.out.println(add(1,2,3,4));
    }
}
