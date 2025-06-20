public class diagonalSum {

    public static void main(String[] args) {

        int arr[][] = { { 1, 2, 3 },
                { 5, 6, 7 },
                { 8, 10, 11 } };

        // int arr[][] = {
        // { 1, 2, 3, 4, 5, 6 },
        // { 7, 8, 9, 10, 11, 12 },
        // { 13, 14, 15, 16, 17, 18 },
        // { 19, 20, 21, 22, 23, 24 },
        // { 25, 26, 27, 28, 29, 30 }
        // };

        int n = arr.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i][i];
            sum += arr[i][n - 1 - i];
        }
        // minus the midlle element only once if size is odd becouse that element
        // calculated twice.
        if (n % 2 != 0) {
            sum -= arr[n / 2][n / 2]; // 3/2 =2
        }
        System.out.println(sum);

    }
}
