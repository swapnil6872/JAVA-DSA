public class spiralMatrix {

    public static void smatrix(int arr[][]) {

        int starRow = 0, endRow = arr.length;
        int starCol = 0, endCol = arr[0].length;

        while (starRow <= endRow && starCol <= endCol) {
            // top
            for (int i = starCol; i < endCol; i++) {

                System.out.print(arr[starRow][i] + " ");
            }
            // right
            for (int j = starRow + 1; j < endRow; j++) {
                  if (starRow==endRow) {
                    break;
                  }
                System.out.print(arr[j][endCol - 1] + " ");
            }

            // bottom
            for (int i = endCol - 2; i >= starCol; i--) {
                if (endCol-2 == starCol) {
                    break;
                }
                System.out.print(arr[endRow - 1][i] + " ");
            }
            // left
            for (int j = endRow - 1 - 1; j > starRow; j--) {
                System.out.print(arr[j][starCol] + " ");
            }

            starCol++;
            starRow++;
            endCol--;
            endRow--;
        }
    }

    public static void main(String[] args) {

        // int arr[][]= { {1,2,3} ,
        //                {5,6,7} ,
        //                {8,10,11}};

        int arr[][] = {
                { 1, 2, 3, 4, 5, 6 },
                { 7, 8, 9, 10, 11, 12 },
                { 13, 14, 15, 16, 17, 18 },
                { 19, 20, 21, 22, 23, 24 },
                { 25, 26, 27, 28, 29, 30 }
        };

        smatrix(arr);

    }

}
