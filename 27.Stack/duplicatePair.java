import java.util.Stack;

public class duplicatePair {

    public static boolean dp(String str){

        Stack<Character> s = new Stack<>();
        for(int i = 0 ; i < str.length(); i++){
            Character ch = str.charAt(i);

            // closing 
            if(ch == ')'){
                int count = 0;
                while (s.peek() != '(') {
                    s.pop();
                    count++;
                }
                if(count <1){
                    return true ; // duplicate
                }else{
                    s.pop(); //openig pair
                }
            }else{
                //opening
                s.push(ch);
            }
        }
        return false;
    }
    public static void main(String[] args) {
        
        String str = "(((a+B) - (a-b)))";

        System.out.println(dp(str));

    }
}
