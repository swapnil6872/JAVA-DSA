import java.util.*;

public class queueWith2stack {

    // with add 0(n) remove + peek = 0(1)
    static class queue {
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        public static boolean isEmpty() {
            return s1.isEmpty();
        }

        // add operation 0(n);
        public static void add(int data) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
            s1.push(data);
            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }
        }

        // remove operation o(1)
        public static int remove() {
            if (isEmpty()) {
                System.out.println("queue is empty");
            }
            return s1.pop();
        }

        public static int peek() {
            if (isEmpty()) {
                System.out.println("queue is empty");
            }
            return s1.peek();
        }
    }

    // with remove+peek 0(n) and add = 0(1);

    static class queue2s {
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        public static boolean isEmpty() {
            return s1.isEmpty();
        }

        public static void add(int data) {
            s1.push(data);
        }

        public static int remove() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
            int front = s2.pop();

            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }
            return front;
        }

        public static int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
            int front = s2.peek();
            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }
            return front;
        }

    }

    public static void main(String args[]) {
        // queue q = new queue();
        queue2s q = new queue2s();

        q.add(1);
        q.add(2);
        q.add(3);

        q.remove();

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
