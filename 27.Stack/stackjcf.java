import java.util.*;

public class stackjcf {

    public static void pushTObtm(int data,Stack<Integer> s){
        if(s.isEmpty()){
            s.push(data);
            return ;
        }

        int top = s.pop();
        pushTObtm(data, s);
        s.push(top);
    }

    public static void reverseStack(Stack<Integer>s){
        if(s.isEmpty()){
            return ;
        }
        int top = s.pop();
        reverseStack(s);
        pushTObtm(top, s);
        
    }
    public  static void printStack(Stack<Integer>s){
        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
    }

    public static String reverseString(String str){
        Stack <Character> s = new  Stack<>();
        int  idx = 0;
        while (idx < str.length() ) {
              s.push (str.charAt(idx));
              idx++;
        }
        StringBuilder result = new StringBuilder();
        while (! s.isEmpty()) {
            char  curr = s.pop();
            result.append(curr);
        } 
        return result.toString();
    }
    public static void main(String[] args) {
        // stack s = new stack();
        // Stack<Integer> s = new Stack<>();
        // s.push(1);
        // s.push(2);
        // s.push(3);
        // s.push(4);

        // System.out.println(reverseString("Swapnil"));

        // pushTObtm(4, s);
        // printStack(s);
        // reverseStack(s);
        // printStack(s);

    }
}