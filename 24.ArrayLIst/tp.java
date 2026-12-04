import java.util.ArrayList;

public class tp {


    // public static int trappingWater( ArrayList<Integer> list){ 
    //     int max = 0;
    //     for (int i = 0 ; i < list.size(); i++){
    //         for(int j =0 ; j < list.size(); j++){
    //            int h = Math.min(list.get(i), list.get(j));
    //            int w = j-i;
    //            int currtwater= h * w;
    //            max = Math.max(max, currtwater);
    //         } 
    //     }
    //     return max ;
    // }

    // 2pointer Approch

    public static int trappingWater(ArrayList<Integer>list){
        int max = 0;
        int lp = 0 ;
        int rp = list.size()-1;

        while(lp < rp){
            int h = Math.min(list.get(lp),list.get(rp));
            int width = rp -lp;
            int cuurWater = h* width;
            max = Math.max(max, cuurWater);

            if(list.get(lp)< list.get(rp) ){
                lp++;
            }else{
                rp--;
            }
        }
        return max;
    }
   public static void main (String args[]){
   ArrayList <Integer> list = new ArrayList<>();
   list.add(12);
   list.add(5);
   list.add(8);
   list.add(5);
   list.add(22);
   list.add(1);
   list.add(5);
   list.add(1);
   System.out.println(trappingWater(list));

  }
}
