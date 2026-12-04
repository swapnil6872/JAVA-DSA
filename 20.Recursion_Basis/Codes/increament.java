public class increament {

    public static void incrementnum(int n){

if(n==1){
    System.out.println(n);
    return ;
}
         incrementnum(n-1);
         System.out.println(n);
         
    }
    public static void main(String args[]){
       incrementnum(10);
    }
    
}
