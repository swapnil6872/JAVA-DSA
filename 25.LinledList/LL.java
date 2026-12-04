public class LL {

    public static class node {

        int data;
        node next;

        public node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static node head;
    public static node tail;
    public static int size;

    public static void addFirst(int data) {
        node newNode = new node(data);
        size++;
        if(head == null){
            head=tail=newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public static void addlast(int data){
        node newNode = new node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public static void addMidde(int data,int idx){
        if(idx==0){
            addFirst(data);
            return;
        }
        // create a newNode 
        node newNode = new node(data);
        size++;
        node temp = head;
        int i = 0 ;
        while( i < idx-1){
            temp=temp.next;
            i++;
        }
        // linking 
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public static int removeFirst(){
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }
        else if(size==1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head= head.next;
        size--;
        return val;
    }

    public static int removeLast(){
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }
        else if(size==1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        node prev = head;
        int i=0;
        
        while( i < size-2){
            prev = prev.next;
            i++;
        }
        int val = tail.data;
        prev.next=null;
        tail=prev;
        size--;

        return val;         
    }
   
    public static int itrSearch(int key){

        node temp = head;
        for(int i = 0 ; i < size  ; i++){
            if(key == temp.data){
                return i;
            }
            temp=temp.next;
        }
        return -1;
    }

    public  static  int helper(int key ,node head){
        if(head == null){
            return -1;
        }
        if(head.data==key){
            return 0;
        }
        int idx = helper(key, head.next);
         if (idx == -1){
            return -1;
         }
         return  idx+1;
    }

    public static int RecSearch(int key){
        return helper(key, head);
    }

    public static void reverseLL(){
        node prev = null ; 
        node curr = head;
        node next;

        while ( curr != null) {
            next = curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
    }

    public static void deleteNthFromEnd(int n){
        // calculating the Size 
        node temp = head ;
        int sz=0;
        while (temp != null) {
            temp=temp.next;
            sz++;
        }
        // if deleteting head 
        if(n == sz){
            head=head.next;
            return ;
        }

        // size-n + 1
        int i = 1 ;
        int iTn= size-n;
        node prev = head;
        while (i <iTn) {
            // System.out.println(prev.next.next.next.data);
            prev=prev.next;
            i++;
        }
        prev.next=prev.next.next;
    }

    public static node mid(node head){
        node fast = head;
        node slow = head;

        while(fast != null  && fast.next != null ){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }

    public static boolean palidrome(){
        if(head==null || head.next==null ){
            return true;
        }
        // 1 find out the mid

        node mid = mid(head);
        
        // 2 reverse the 2nd half  right-side part 

        node prev= null;
        node curr = mid;
        node next;

        while (curr != null) {
            next= curr.next;
            curr.next=prev;
            prev =curr;
            curr = next;
        }
        
        // 3 check firsthalf == == righthalf

        node temp = head;
        while (prev != null) {
            if(temp.data != prev.data){
                return false;
            }
                temp=temp.next;
                prev=prev.next;
             
        }
        return true;

    }

    public static void printll(){
        if(head ==null){
             System.out.println("LL is empty");
             return;
        }
        node temp = head;
        while ( temp != null){
             System.out.print(temp.data +""+"=> ");
             temp=temp.next;
        }
    }
    public static void main (String[] args) {
        // LinkedList ll= new LinkedList();

        addFirst(1);
        addlast(2);
        // addlast(3);
        addlast(2);
        addlast(1);
        // addMidde(90, 1);
        // removeFirst();
        // System.out.println(removeLast());
        // System.out.println(itrSearch(69));
        // System.out.println(RecSearch(69));
        // printll();
        // reverseLL();
        // printll();
        // System.out.println("\nsize=> "+size);
        // deleteNthFromEnd(3);
        // printll();
        // System.out.println(mid(head));
        // System.out.println(palidrome());
    }
}