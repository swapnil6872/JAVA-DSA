public class doubleLL {
    public class node {
        int data ;
        node next;
        node prev;

        public node ( int data){
            this.data = data;
            this.next = null ; 
            this.prev = null ; 
        }  
    }

    public static node head; 
    public static node tail;
    public static int size;


    // addFirst 

    public  void addFirst(int data){
        node newnode = new node(data);
        size++;
        if(head == null){
            head = tail = newnode;
            return;
        }
        newnode.next = head;
        head.prev= newnode;
        head = newnode;
    }

     // addLast 
     public void addLast ( int data){
         node newnode = new node(data);
         size++;
        if(head == null){
            head = tail = newnode;
            return;
        }
        newnode.next = null;
        newnode.prev = tail;
        tail.next=newnode;
        tail=newnode;
     }
  
     // remove fist 
     public int removeFirst(){
        if(head == null){
           System.out.print("Dl is Empty");
           return -1 ;
        }
        if(size == 1){
            int val = head.data;
            head = tail = null;
             size--;
            return val;
    
        }
        int val = head.data;
        head = head.next;
        head.prev= null;
        size--;
        return val;

     }

     public int removeLast(){
        if(head == null){
           System.out.print("Dl is Empty");
           return -1 ;
        }
        if(size == 1){
            int val = head.data;
            head = tail = null;
             size--;
            return val;
    
        }
        int val = tail.data;
        node temp = tail.prev;
        tail.prev=null;
        temp.next =null;
        tail=temp;
        size--;
        return val;

     }

    public static void printll(node head){
        node temp = head;
        while(temp != null){
            System.out.print(temp.data+ "<=>");
            temp = temp.next;
        }
        System.out.println("null");
    }



    public static void main(String[] args) {
        doubleLL  ll = new doubleLL();

        
         ll.addFirst(2);
         ll.addFirst(1);
         ll.addLast(3);
        //  ll.removeFirst();
        //   ll.removeFirst();
        //    ll.removeFirst();
        ll.removeLast();
        printll(head);
        System.out.println(size);


    }
}
