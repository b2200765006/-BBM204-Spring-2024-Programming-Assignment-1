public class RadixSort {
    public static void sort(int[] A, int d) {
        for (int pos = 1; pos <= d; pos++) {
            A = countingSort(A, pos);
        }
    }
    private static int[] countingSort(int[] A, int pos) {
        int[] count = new int[10];
        int[] output = new int[A.length];
        int size = A.length;

        for (int i = 0; i < size; i++) {
            int digit = getDigit(A[i], pos);
            count[digit]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = size - 1; i >= 0; i--) {
            int digit = getDigit(A[i], pos);
            output[count[digit] - 1] = A[i];
            count[digit]--;
        }

        System.arraycopy(output, 0, A, 0, size);

        return A;
    }

    private static int getDigit(int num, int pos) {
        return (num / (int) Math.pow(10, pos - 1)) % 10;
    }
}

