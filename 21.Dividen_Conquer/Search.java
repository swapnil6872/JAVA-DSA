public class Search {
 
    public static int RSearch(int arr[] , int tar ,int si ,int ei){

        // base case
         if ( si > ei){
            return -1;
         }

        //kaam 
         // find mid 
         int mid = si + (ei -si) / 2 ;

           //  case found 
           if (arr[mid]==tar){
            return mid ;
           }

            //mid on  L1
           if(arr[si] <= arr[mid]){
               // case a : left 
               if(arr[si] <= tar && tar <=arr[mid] ){
                   return RSearch(arr, tar, si, mid);
               } else{
                // case b : right
                 return RSearch(arr, tar, mid+1, ei);

               }
           }

           // mid on l2 
           else{
             // case c  : right 
              if( arr[mid] <= tar && tar<= arr[ei] ){
                return RSearch(arr, tar, mid+1, ei);
              }
              // case d : left 
              else{
               return RSearch(arr, tar, si, mid-1);
              }
         }
    }
 
    public static void main (String args[]){
        int arr[]= {4,5,6,7,0,1,2}; 
        int tr = 0 ;
        int tx = RSearch(arr, tr, 0, arr.length-1);
        System.out.println(tx);

    }

    
}
