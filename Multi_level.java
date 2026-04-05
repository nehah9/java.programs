interface A {
    void showA();
}
interface B {
    void showB();
}
// Multiple inheritance using interfaces
class C implements A, B {
    public void showA() {
        System.out.println("Interface A method");
    }
    public void showB() {
        System.out.println("Interface B method");
    }
}
public class Multi_level {
    public static void main(String[] args) {
        C obj = new C();
        obj.showA();
        obj.showB();
    }
}