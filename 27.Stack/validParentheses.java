import java.util.Stack;

public class validParentheses {

    public static boolean isVaid(String str){
        Stack<Character> s = new Stack<>();

        for(int i = 0  ; i < str.length() ; i++){

            Character ch = str.charAt(i);  
            if( ch == '(' || ch == '{' || ch == '['  ){
                s.push(ch);
            } else{
                //all ch are closing tags like ((((((
                if(s.isEmpty()){
                    return false;
                }
                if( s.peek() == '{' && ch == '}' || s.peek() == '(' && ch==')' || s.peek()=='[' && ch==']'){
                    s.pop();
                }
            }
        }

        if(s.isEmpty()){
            return true;
        }
        else{
            return  false;
        }
    }
    public static void main(String[] args) {

        String str = "((())){}()(({}()))";
        // String str1 = "{}";

        System.out.println(isVaid(str));

    
    }
}
