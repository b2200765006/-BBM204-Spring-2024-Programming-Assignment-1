import java.util.Arrays;

public class SortingTest {


    public static long testSortingAlgorithm(int[] durations, String algorithm) {
        switch (algorithm) {
            case "CombSort":
                long startTime = System.currentTimeMillis();
                CombSort.sort(durations);
                return System.currentTimeMillis() - startTime;
            case "InsertionSort":
                startTime = System.currentTimeMillis();
                InsertionSort.sort(durations);
                return System.currentTimeMillis() - startTime;
            case "ShakerSort":
                startTime = System.currentTimeMillis();
                ShakerSort.sort(durations);
                return System.currentTimeMillis() - startTime;
            case "ShellSort":
                startTime = System.currentTimeMillis();
                ShellSort.sort(durations);
                return System.currentTimeMillis() - startTime;
            case "RadixSort":
                startTime = System.currentTimeMillis();
                int maxDigits = getMaxDigits(durations);
                RadixSort.sort(durations, maxDigits);
                return System.currentTimeMillis() - startTime;
            default:
                throw new IllegalArgumentException("Unknown algorithm: " + algorithm);
        }
    }


    private static int getMaxDigits(int[] A) {
        int max = Arrays.stream(A).max().getAsInt();
        return (int) Math.log10(max) + 1;
    }
}
