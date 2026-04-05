public class Methodoverloading {
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
    double add(double a,double b){
        return a+b;
    }
public static void main(String[] args){
    Methodoverloading m=new Methodoverloading();
    System.out.println(m.add(10,20));
    System.out.println(m.add(10,20,30));
    System.out.println(m.add(10.10,20.20));
}
}
