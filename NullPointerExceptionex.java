public class NullPointerExceptionex {
    public static void main(String[] args) {
     try{
        String s=null;
        System.out.println(s.length());
     }   
     catch(NullPointerException e){
        e.printStackTrace();
     }
     System.out.println("s is pointing to null value");
    }
}