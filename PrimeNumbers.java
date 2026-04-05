class PrimeNumbers{
    public static void main(String[] args){
        for(int n=0;n<=100;n++){
            boolean isprime=true;
            if(n<=1) continue;
            for(int i=2;i<n;i++){
                if(n%i==0){
                    isprime=false;
                    break;
                }
            }
            if(isprime)
                System.out.print(n +" ");
        }
    }
}