public class factorial {

    public static int fact(int n){
if(n==1){
    return 1;

}
       
     int fmn =fact(n-1);
     int fn = n * fmn ;
     
     return fn ;
    }

    public static void main(String args[]){
        
         System.out.println( fact(5));
    }
    
}
