public class nsum {
 
    // print sum of n natural numbers 
    public static int nsumm(int n){

        if(n==0){
            return 0;
        }
          int nn= n +nsumm(n-1);
          
     return nn;
    }
    public static void main (String args[]){
        System.out.println(nsumm(5));
    }
}
