import java.util.ArrayList;
public class prac{

public static void Rprint( ArrayList<Integer>list){
     
    for(int i = list.size()-1; i>= 0; i--){
        System.out.println(list.get(i) + " ");
   }
   System.out.println();
   }
public static void main(String[] args) {

   ArrayList <Integer>  list = new ArrayList<>();

   list.add(1);
   list.add(2);
   list.add(3);
   list.add(4);
   list.add(5);
   list.add(6);
   list.add(7);
   list.add(8);
   
   Rprint(list);

     }
    }