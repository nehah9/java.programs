class Casting{
    public static void main(String[] args){
        //typecasting--widening->smaller to higher
        int x=10;
        double y=x;
        System.out.println(y);
        //narrowing->higher to smaller
        double a=2345.234;
        int b=(int)a;
        System.out.println(a);
    }
}