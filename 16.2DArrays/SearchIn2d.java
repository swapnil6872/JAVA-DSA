public class SearchIn2d {

    public static int search(int arr[][], int key) {
        int row = 0;
        int col = arr[0].length - 1;

        while (row < arr.length && col >= 0) {
            if (arr[row][col] == key) {
                System.out.print("the key is on index" + row + "," + col);
                return 0;
            } else if (key < arr[row][col]) {
                col--;
            } else {
                row++;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        int arr[][] = { { 1, 5, 9, 11 },
                { 14, 20, 21, 26 },
                { 30, 34, 43, 50 } };

        search(arr, 50);
    }
}
