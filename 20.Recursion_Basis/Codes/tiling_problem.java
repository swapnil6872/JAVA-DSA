public class tiling_problem {



    public static int tiling_problems(int n){

        // base case 

        if ( n == 0 || n==1 ){
            return 1 ;
        }

        // kaam 
        // vetical choice 
        int fnm1 = tiling_problems(n-1);

        // horizant Chice 
        int fnm2 = tiling_problems(n-2);

         int totolways= fnm1+ fnm2 ;

         return totolways ;

    }

    public static void main ( String args[]){

        System.out.println(tiling_problems(3));

         

    }
    
}
