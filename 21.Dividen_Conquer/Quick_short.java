public class Quick_short {

    
    public static void printarr(int arr[]){
        for(int i=0 ; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }

    public static void Quickshort(int arr[],int si,int ei){
     if(si >= ei ){
        return; 
     }
  
      // lastelimet
      int pinx=   partaion(arr,si,ei);
      Quickshort(arr ,si , pinx-1); //left part
      Quickshort(arr ,pinx+1,ei );    //right part
    }

    public static  int partaion(int arr[],int si,int ei){

        int pivot = arr[ei];
        int i = si-1;  // make a space for eliment smaller than pivot
  
         for(int j=si; j<ei ; j++){
            if(arr[j] < pivot){
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp ;
            }
         }
                i++;
                int temp = pivot;
                arr[ei] = arr[i]; // 
                arr[i] = temp ;
                return i ;

    }

    public static void main (String args[]){

        int arr[] = {6,3,9,8,2,5};
        Quickshort(arr,0,arr.length-1);
        printarr(arr);
        
    }
    
}
