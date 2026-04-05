class Demo{
    static int x=10; //static
    int y=20;     //instance
    void show()
    {
        int z=30; //local
        System.out.println("static:"+x);
        System.out.println("instance:"+y);
        System.out.println("LOcal:"+z);

    }
}
public class Types{
    public static void main(String args[])
    {
        Demo obj=new Demo();
        obj.show();
        Demo obj2=new Demo();
        obj2.y=40;
        obj2.show();
    }
}