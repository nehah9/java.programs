import java.util.ArrayList;

public class ListArray {
    public static void main(String[] args) {
    ArrayList<String> al = new ArrayList<>();
    al.add("c");
    al.add("java");
    al.add("python");
    al.add(1,"cpp");
    System.out.println(al.get(0));
    System.out.println(al);
    for(String s : al)
    {
        System.out.println(s);
    }
    System.out.println("Arraylist size : "+al.size());
    al.set(0,"C programming");
    al.forEach(System.out::println);
    al.remove("C programming");
    System.out.println(al.contains("C Programming"));

}
}