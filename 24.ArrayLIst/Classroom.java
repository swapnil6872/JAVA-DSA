import java.util.ArrayList;

public class Classroom{
    
   
   
    public static void main(String args[]){
   
         ArrayList<Integer> list = new ArrayList<>();
       //   ArrayList<Boolean> list2= new ArrayList<>();
       //   ArrayList<String> list3= new ArrayList<>();
  // add oprations
          
         list.add(1);
         list.add(2);
         list.add(3);
         list.add(4);
         list.add(5);

        list.add(1,9);
         System.out.println(list);

         // get opration

        //  int ff= list.get(3);
        //  System.out.println(ff);


         // remove operation
        //   int n3 = list.remove(3);
        //   System.out.println(n3);

          // set element at  index opertations
   
           list.set(3,9);
           System.out.println(list);


           // contains
           System.out.println(list.contains(4));
           System.out.println(list.contains(11));



    } 
}