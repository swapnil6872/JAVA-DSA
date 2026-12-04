 import java.util.ArrayList; 

public class Size {
    
    public static void main( String args[]){

        ArrayList<Integer> list = new ArrayList<>();
        // ArrayList<Boolean> list2= new ArrayList<>();
        // ArrayList<String> list3= new ArrayList<>();
         
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println(list.size());
    
    //     for(int i= 0 ; i < list.size() ; i++){
    //         System.out.println(list.get(i) + "");
    //     }
    //     System.out.println();



    // reverse print 0(n)

    for(int i = list.size()- 1; i>= 0; i--){
         System.out.println(list.get(i) + " ");
    }
    System.out.println();
    }
}
