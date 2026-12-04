public class decnum {


    public static void decno(int n){
        if(n==1){
            System.out.println(n);
            return;
        }


        System.out.println(n);
        decno(n-1);
    }
    public static void main (String args[]){
        decno(10);
    }
    
}
