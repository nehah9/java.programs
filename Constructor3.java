public class Constructor3 {
    int id;
    String name;
    int age;
    String branch;
    Constructor3(){
       System.out.println("Default Constructor");
    }
    Constructor3(int id,String name){
        this.id=id;
        this.name=name;
    }
    Constructor3(int id,String name,int age){
        //constructor chaining
        this(id,name);
        this.age=age;
    }
    Constructor3(int id,String name,int age,String branch){
        this(id,name,age);
        this.branch=branch;
    }
    void display(){
        System.out.println("id:"+id+" Name:"+name+" Age:"+age+" Branch:"+branch);
    }
    public static void main(String[] args){
        Constructor3 obj4=new Constructor3();
        Constructor3 obj1=new Constructor3(1,"kallu");
        Constructor3 obj2=new Constructor3(1,"kallu",18);
        Constructor3 obj3=new Constructor3(1,"kallu",18,"AIML");
        obj4.display();
        obj1.display();
        obj2.display();
        obj3.display();
    }
}
