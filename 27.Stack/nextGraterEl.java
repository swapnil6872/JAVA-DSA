import java.util.Stack;

public class nextGraterEl{

    public static void nextGTE(int[] arr, int nge[]) {

        Stack<Integer> s = new Stack<>();

        for (int i = arr.length - 1; i >= 0; i--) {
            while (!s.isEmpty() &&  arr[s.peek()] <=arr[i]){
                s.pop();
            }

            if(s.isEmpty()){
                nge[i]= -1;
            }else{
                nge[i]= arr[s.peek()];
            }
            s.push(i);
        }
    }

    public static void main(String[] args) {
        int arr[]= { 6,8,0,1,3};
        int nge[] = new int[arr.length];

        nextGTE(arr, nge);

        for(int i = 0 ; i < nge.length ; i ++ ){
            System.out.print(nge[i]+" ");
        }
    }
}