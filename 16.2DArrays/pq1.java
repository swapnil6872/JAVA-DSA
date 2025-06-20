public class pq1 {
    public static void main(String[] args) {
        int row = 2, column = 3;
        int[][] matrix = { { 2, 3, 7 },
                { 5, 6, 7 } };

        // orignal array
        System.out.print("oprignal array \n");
        prit(matrix);
        int Transpose[][] = new int[column][row];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                Transpose[j][i] = matrix[i][j];
            }
        }
        System.out.print("Transpose Array \n");
        prit(Transpose);
    }

    public static void prit(int arr[][]) {

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
  // Question 3 :Write a program to FindTransposeofa Matrix.
    // What is Transpose?
    // Transpose of a matrix is the process ofswapping therows to columns. For a 2x3
    // matrix,
    // Matrix
    // a11 a12 a13
    // a21 a22 a23
    // Transposed Matrix
    // a11 a21
    // a12 a22
    // a13 a23
