public class spiralMatrix {

    public static void smatrix(int arr[][]) {

        int starRow = 0, endRow = arr.length;
        int starCol = 0, endCol = arr[0].length;
       

        while (starCol < endCol && starRow < endRow) {

            // ➤ top
            for (int i = starCol; i < endCol; i++) {
                System.out.print(arr[starRow][i] + " ");
            }
            starRow++;

            // ➤ right
            for (int j = starRow; j < endRow; j++) {
                System.out.print(arr[j][endCol - 1] + " ");
            }
            endCol--;

            // ➤ bottom
            if (starRow < endRow) {
                for (int i = endCol - 1; i >= starCol; i--) {
                    System.out.print(arr[endRow - 1][i] + " ");
                }
                endRow--;
            }

            // ➤ left
            if (starCol < endCol) {
                for (int j = endRow - 1; j >= starRow; j--) {
                    System.out.print(arr[j][starCol] + " ");
                }
                starCol++;
            }
        }
    }

    public static void main(String[] args) {
        int arr[][] = {
            { 1, 2, 3, 4 },
            { 5, 6, 7, 8 },
            { 9, 10, 11, 12 },
            { 14, 15, 16, 17 }
        };

        smatrix(arr);
    }
}
