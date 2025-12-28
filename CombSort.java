public class CombSort {
    public static void sort(int[] array) {
        int n = array.length;
        int gap = n;
        double shrinkFactor = 1.3;
        boolean sorted = false;

        while (!sorted) {
            gap = (int) (gap / shrinkFactor);
            if (gap <= 1) {
                gap = 1;
                sorted = true;
            }

            for (int i = 0; i + gap < n; i++) {
                if (array[i] > array[i + gap]) {
                    // Swap işlemi
                    int temp = array[i];
                    array[i] = array[i + gap];
                    array[i + gap] = temp;
                    sorted = false; 
                }
            }
        }
    }
}

