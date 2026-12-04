
public class linkedList {


    public class node{
        int data;
        node next;
      public node(int data){
        this.data = data ;
        this.next = null ;
      }
    }
    public static node head;
    public static node tail;
    public static int  size;

    public void addFirst(int data){
        //step 1 = create new node 
        node newnode = new node(data);
        size ++;
        //step 2 = check if the list is empty
        if(head == null){
        head =tail =newnode; 
        return;
        }
       // step 2 = newnode next = head
        newnode.next = head ; // link 
      
       // step 3 = head = newnode
           head = newnode;
      
    }
    public void addLast(int data){
      //step 1 = create new node
      node newnode = new node(data);
      size ++;
      //step 2 = check if the list is empty
      if(head == null){
        head = tail = newnode ;
        return;
        }
       tail.next = newnode;
       // step 3 = tail = newnode
       tail = newnode ;
    }

    public void print () {
          if (head==null)  {
            System.out.println("LL is empty");
              return;
          }

         node temp = head;
         while (temp != null) {
          System.out.print(temp.data + "->");
          temp = temp.next;
         }
         System.out.println("null");
    } 

    public void add(int idx , int data){
          if(idx == 0 ){
            addFirst(data);
            return;
          }
           node newnode = new node(data);
           size ++;
           node temp = head;
           int i = 0 ;
           while ( i< idx-1) {
              temp = temp.next;
              i++; 
           }
           newnode.next = temp.next;
           temp.next = newnode;
    }
     
    public int  removeFirst(){
           if(size ==0 ){
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
          }else if(size ==1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
          }
        int val = head.data;
        head = head.next;
        size --;
        return val;
    }


    public int removeLast(){
      if(size == 0){
        System.out.println("LL is empty");
      }else if(size == 1){
        int val = head.data;
        head  = tail = null;
        size= 0;
        return val;
      }

      // prev : i = size -2
       node prev = head;
      for(int i = 0 ; i<size-2 ; i++){
        prev = prev.next;
      }

      int val = head.next.data ;// tail.data'
      prev.next = null;
      tail =prev;
      size--;
      return val;
    }

    public  int itrSearch(int key){
         node temp = head;
         int i =0;

         while (temp.next != null){
              if(temp.data == key){
                return i ;
              }

              temp = temp.next;
              i++;
         }

         return -1 ;
        
    }

    public int helper(node head, int key){
       if(head == null){
        return -1;
       }
       if(head.data == key){
         return 0 ;
       }

       int idx = helper(head.next,key);
       if(idx ==  -1 ){
            return -1;
       }
       return idx +1 ;
    }

    public int recSearch(int key){
         return helper(head,key);
    }


    public void deleteNthFromEnd(int n){

      // calculate size 
      int sz = 0 ;
      node temp = head ;
      while(temp != null){
         temp = temp.next;
         sz++;
      }
      // 
      if(n==sz){
        head = head.next; // remove first opration;
        return;
      }
      //size-n 
      int i = 1;
      int iToFind = sz-n;
      node prev = head;
      while ( i < iToFind ) {
           prev = prev.next;
            i++;
      }
         prev.next=prev.next.next;

         return;
    }

     public static void main(String[] args) {
        linkedList ll = new linkedList();
          
        ll.addFirst(2);
      
        ll.addFirst(1);
        
        ll.addLast(3);
        
        ll.addLast(4);
       
        ll.print();
        ll.add(1,9);

        ll.print();
        // System.out.println(size);
        // ll.print();
        //  ll.removeFirst();
        // ll.print();

        // ll.removeLast();
        // ll.print();

        // System.out.println(ll.recSearch(3));
        // System.out.println(ll.recSearch(12));
        // ll.deleteNthFromEnd(3);
       

     }
}