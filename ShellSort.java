public class ShellSort {
    public static void sort(int[] A) {
        int n = A.length;
        int gap = n / 2;


        while (gap > 0) {

            for (int i = gap; i < n; i++) {
                int temp = A[i];
                int j = i;


                while (j >= gap && A[j - gap] > temp) {
                    A[j] = A[j - gap];
                    j -= gap;
                }

                A[j] = temp;
            }


            gap /= 2;
        }
    }
}

