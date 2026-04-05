public class NumberFormatExceptionEx {
    public static void main(String[] args) {
        try{
            int a=Integer.parseInt("abc");
            System.out.println(a);
        }
        catch(ArrayIndexOutOfBoundsException ar)
        {
            System.out.println(ar.getMessage());
        }
        catch(NullPointerException n)
        {
            System.out.println(n.getMessage());
        }
        catch(NumberFormatException e)
        {
            System.out.println(e.getMessage());
        }
    }
}