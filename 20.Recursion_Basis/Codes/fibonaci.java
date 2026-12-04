public class fibonaci {
    // print nth fibonalci searies number 
  
     public static int fibonacii(int n ){
       
        if(n==0 || n==1){
            return n;
        }
     

         int fnm1=fibonacii(n-1);
         int fnm2=fibonacii(n-2);
         int fn = fnm1+fnm2;
         return fn ;
     }
    public static void main( String args[]){
        System.out.println(fibonacii(25));
    }
    
}
