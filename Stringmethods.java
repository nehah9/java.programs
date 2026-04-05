class Stringmethods{
    public static void main(String[] args){
        String str1="Java Programming";
        String str2="Python Programming";
        String str3="Java";
        String str4="python";
        String str5="Java is fun,java is powerful languages";
        //string length
        System.out.println(str1.length());
        //Character at the particular index
        System.out.println(str2.charAt(3));
        //equals
        System.out.println(str1.equals(str3));
        //Equals ignore case
        System.out.println(str1.equalsIgnoreCase(str3));
        //indexof
        System.out.println(str1.indexOf('a'));
        //last index of
        System.out.println(str1.lastIndexOf('a'));
        //replace
        System.out.println(str1.replace('a','@'));
        //replacefirst
        System.out.println(str5.replaceFirst("Java","python"));
        //repalce all
        System.out.println(str1.replaceAll("@","#"));
        //tolowercase
        System.out.println(str4.toLowerCase());
        //touppercase
        System.out.println(str3.toUpperCase());
    }
}