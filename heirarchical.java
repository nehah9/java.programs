class Animal{
    void eat(){
        System.out.println("Animals can eat");
    }
    void makesound(){
        System.out.println("Animals make sound meow!!");
    }
}
class Cat extends Animal{
    void meow(){
        System.out.println("Cat Meows");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog Barks");
    }
}
public class heirarchical {
    public static void main(String[] args){
        Animal a=new Animal();
        a.eat();
        a.makesound();
        Cat c=new Cat();
        c.meow();
        Dog d=new Dog();
        d.bark();
    }
}
