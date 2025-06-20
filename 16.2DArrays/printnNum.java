public class printnNum {
    public static int n(int arr[][]) {
        int r = arr.length;
        int c = arr[0].length;

        // Print the number of 7’s that are inthe 2d array
        int count = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (arr[i][j] == 7) {
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {

        int[][] arr = { { 4, 7, 8 },
                { 8, 8, 7 } };

          
            System.out.println(  n(arr));

    }

}
