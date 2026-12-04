import java.util.ArrayList;
public class shortedandRoated {
    
    public static boolean pairsum(ArrayList<Integer>list,int target){
       
        int b = -1;
        int lp =  0;
        for(int i = 0 ; i < list.size() ; i++){

            if(list.get(i) > list.get(i+1)){
                b = i ;
                lp = i+1;
                break;  
            }
        }
       
        int rp = b;   
          while(lp < rp){
            
          }

      return false;
    }
            public static void main(String args[]){
                ArrayList <Integer> list = new ArrayList<>();
                list.add(11);
                list.add(12);
                list.add(7);
                list.add(8);
                list.add(9);
                list.add(10);
                
               

            }
   }
