public class Recursion{


   //  public static int sqr(int n,int x){
   //    // base case
   //   if(n==1){
   //      return x;
   //   }
   //       sqr(n-1);
   //       return x*n;
   //  }

    public static  int fib(int n){
       if(n==0 || n==1){
         return 1;
       }
       int fib= fib(n-1 ) + fib(n-2);
       return fib;
    }

    public static int tiling(int n){
      if(n==0 || n==1){
         return  1 ;
      }
      // hori
      int hori =  tiling(n-1);
      int ver=  tiling(n-2);
      return  hori+ver;
    }
    
    public static void printbina(int n , int lp,String str){
      if(n==0){
         System.out.println(str);
         return; 
      }
      printbina(n-1, 0, str+"0");
      if(lp==0){
         printbina(n-1, 1, str+'1');
      }
    }
 public static void main (String args[]){
   //   sqr(4,2);
     System.out.println(tiling(12));
     
 }
}