public class printbinary_string {
    
  
     public static  void printbinSting(int n , int lastplace ,String str){
        // basee case 

        if ( n== 0){
            System.out.println(str);
            return;
        }

        // work 
         printbinSting(n-1,0, str+"0");

         if(lastplace == 0){
            printbinSting(n-1, 1, str+"1");
         }
          

      }  

    public static void main ( String args[]){
         printbinSting(3, 0,"");
    }
    
}
