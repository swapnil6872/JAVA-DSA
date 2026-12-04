public class friends_pair {
    public static int friendspair(int n ){

        if (n== 1 || n==2){
            return n ;
        }

        // single 
        // choice 
        int fnm1 = friendspair(n-1);

        // pair 
        int fnm2 = friendspair(n-2);
        int pairways = (n-1) * fnm2 ;
        
        // totot wAYAS

      int totolways = fnm1+pairways ;

      return totolways ;

    }

    public static void main (String arrgs[]){

        System.out.println(friendspair(3));


    }
    
}
