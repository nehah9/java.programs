class Add{
    int add(int a,int b)
    {
        return a+b;
    }
}
public class StaticMethod2 {
    public static void main(String[] args){
        Add obj1=new Add();
        System.out.println(obj1.add(9,5));
        Add obj2=new Add();
        System.out.println(obj2.add(2,4));
    }
}
