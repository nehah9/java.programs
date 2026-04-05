public class StringBuildermethods {
    public static void main(String args[])
    {
        StringBuilder sb=new StringBuilder("java");
        //capacity
        System.out.println("capacity:"+sb.capacity());
        //length
        System.out.println("length:"+sb.length());
        //append
        System.out.println("append:"+sb.append("programming"));
        //insert
        //java programming 
        sb.insert(4,"language");
        System.out.println(sb);
        //replace  (start,end)
        sb.replace(0,4,"Python");
        System.out.println(sb);
        //delete
        sb.delete(6,14);
        System.out.println(sb);
        //deletecharat
        sb.deleteCharAt(7);
        System.out.println(sb);
        
    }
}
