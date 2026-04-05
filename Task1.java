class addition{
    //method overloading
    static int add(int a,int b)
    {
        return (a+b);
    }
    static double add(double a,double b)
    {
        return (a+b);
    }
    static double add(double a,double b,double c)
    {
        return (a+b+c);
    }
}

public class Task1 {
    public static void main(String[] args){
        System.out.println(addition.add(2,5));
        System.out.println(addition.add(1.32,51.34));
        System.out.println(addition.add(2.345,5.456,6.67));
    }
}
