import java.util.Arrays;
public class String1 {
    public static void main(String[] args){
        String s1="   Java  Programming";
        String s2="Python       ";
        String s3="Java programming is fun ,Java is Easy";
        //trim
        System.out.println(s1);
        System.out.println(s1.trim());
        //substring
        System.out.println(s1.substring(3));
        System.out.println(s1.substring(5,13));
        System.out.println(s1.substring(10));
        System.out.println(s1.contains("Java"));
        //compare to
        System.out.println(s1.compareTo(s2));
        char ch[]=s2.toCharArray();
        System.out.println(Arrays.toString(ch));
        //split
        String str[]=s3.split(" ");
        System.out.println(Arrays.toString(str));
        //concat
        s1=s1.concat(s2);
        System.out.println(s1);
        //is empty
        System.out.println(s1.isEmpty());
    }
}
