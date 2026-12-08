import java.util.*;

public class deque{

    // stack & Queue using Deque 

    static class stack {
        Deque<Integer> deque = new LinkedList<>();
        
        //add
        public void push(int data){
            deque.addLast(data);
        }

        //pop
        public int pop(){
            return deque.removeLast();
        }

        //peek

        public int peek(){
            return deque.getLast();
        }
    }

    // Queue using Deque 

        static class Queue {
        Deque<Integer> deque2 = new LinkedList<>();
        
        //add
        public void add(int data){
            deque2.addLast(data);
        }

        //pop
        public int remove(){
            return deque2.removeFirst();
        }

        //peek

        public int peek(){
            return deque2.getFirst();
        }
    }
    public static void main(String[] args) {
        stack s = new stack();
        s.push(1);
        s.push(2);
        s.push(3);
        System.out.println("peek" + s.peek());
        System.out.println(s.pop());
                System.out.println(s.pop());
                        System.out.println(s.pop());

        Queue  q = new Queue ();

        q.add(1); q.add(2); q.add(3);

        System.out.println("peek " + q.peek());
        System.out.println(q.remove());
                System.out.println(q.remove());
                        System.out.println(q.remove());
    }
}