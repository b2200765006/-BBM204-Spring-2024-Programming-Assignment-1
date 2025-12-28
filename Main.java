import org.knowm.xchart.*;
import org.knowm.xchart.style.Styler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String args[]) throws IOException {
        String filePath = "C:\\Users\\marda\\IdeaProjects\\Ass1_204\\src\\TrafficFlowDataset.csv";
        int[] maxRows = {500, 1000, 2000, 4000, 8000, 16000, 32000, 64000, 128000, 250000};



        double[][] randomTimings = new double[5][maxRows.length];
        double[][] sortedTimings = new double[5][maxRows.length];
        double[][] reversedTimings = new double[5][maxRows.length];


        String[] algorithms = {"CombSort", "InsertionSort", "ShakerSort", "ShellSort", "RadixSort"};

        for (int i = 0; i < maxRows.length; i++) {
            int n = maxRows[i];
            int[] durations = CSVReader.readFlowDurations(filePath, n);

            // **Experiment 1**: Random Data


            for (int j = 0; j < 5; j++) {


                long totalTime = 0;
                for (int k = 0; k < 10; k++) {
                    int[] dataToSort = Arrays.copyOf(durations, durations.length);
                    totalTime += SortingTest.testSortingAlgorithm(dataToSort, getAlgorithmName(j));

                }
                randomTimings[j][i] = totalTime / 10;




            }

            // **Experiment 2**: Sorted Data
            int[] sortedDurations = Arrays.copyOf(durations, durations.length);
            Arrays.sort(sortedDurations);


            for (int j = 0; j < 5; j++) {

                long totalTime = 0;
                for (int k = 0; k < 10; k++) {
                    int[] dataToSort = Arrays.copyOf(sortedDurations, sortedDurations.length);
                    totalTime += SortingTest.testSortingAlgorithm(dataToSort, getAlgorithmName(j));

                }
                sortedTimings[j][i] = totalTime / 10;



            }

            // **Experiment 3**: Reversely Sorted Data
            int[] reversedDurations = Arrays.copyOf(sortedDurations, sortedDurations.length);
            reverseArray(reversedDurations);


            for (int j = 0; j < 5; j++) {


                long totalTime = 0;
                for (int k = 0; k < 10; k++) {
                    int[] dataToSort = Arrays.copyOf(reversedDurations, reversedDurations.length);  // Her seferinde orijinal veriyi kopyala

                    totalTime += SortingTest.testSortingAlgorithm(dataToSort, getAlgorithmName(j));

                }
                reversedTimings[j][i] = totalTime / 10;


            }
        }


        System.out.println("\nRandom Data Performansı:");
        printTimings(randomTimings, maxRows);

        System.out.println("\nSorted Data Performansı:");
        printTimings(sortedTimings, maxRows);

        System.out.println("\nReversed Data Performansı:");
        printTimings(reversedTimings, maxRows);


        plotResults("Random Data", maxRows, randomTimings);
        plotResults("Sorted Data", maxRows, sortedTimings);
        plotResults("Reversed Data", maxRows, reversedTimings);
        plotRandomAndSortedComparison(maxRows, randomTimings, sortedTimings);
    }


    public static void printFirst100Values(int[] array) {
        for (int i = 0; i < Math.min(array.length, 100); i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();  // Yeni satır
    }


    public static void printTimings(double[][] timings, int[] inputSizes) {
        String[] algorithms = {"CombSort", "InsertionSort", "ShakerSort", "ShellSort", "RadixSort"};
        for (int i = 0; i < 5; i++) {
            System.out.print(algorithms[i] + " algoritması için: ");
            for (int j = 0; j < inputSizes.length; j++) {
                System.out.print(inputSizes[j] + " input boyutunda ortalama süre: " + timings[i][j] + " ms, ");
            }
            System.out.println();
        }
    }


    public static void plotResults(String title, int[] inputSizes, double[][] timings) {
        String[] algorithms = {"CombSort", "InsertionSort", "ShakerSort", "ShellSort", "RadixSort"};


        XYChart chart = new XYChartBuilder().width(800).height(600).title(title)
                .xAxisTitle("Input Size").yAxisTitle("Time (ms)").build();


        for (int i = 0; i < 5; i++) {

            chart.addSeries(algorithms[i], toDoubleArray(inputSizes), timings[i]);
        }


        chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideNE);
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);


        try {
            BitmapEncoder.saveBitmap(chart, title + "_Performance.png", BitmapEncoder.BitmapFormat.PNG);
        } catch (IOException e) {
            e.printStackTrace();
        }
        new SwingWrapper(chart).displayChart();
    }


    public static void plotRandomAndSortedComparison(int[] inputSizes, double[][] randomTimings, double[][] sortedTimings) {
        String[] algorithms = {"CombSort", "InsertionSort", "ShakerSort", "ShellSort", "RadixSort"};


        XYChart chart = new XYChartBuilder().width(800).height(600).title("Random vs Sorted Data Performance")
                .xAxisTitle("Input Size").yAxisTitle("Time (ms)").build();


        for (int i = 0; i < 5; i++) {

            chart.addSeries(algorithms[i] + " - Random", toDoubleArray(inputSizes), randomTimings[i]);
        }


        for (int i = 0; i < 5; i++) {

            chart.addSeries(algorithms[i] + " - Sorted", toDoubleArray(inputSizes), sortedTimings[i]);
        }


        chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideNE);
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);


        try {
            BitmapEncoder.saveBitmap(chart, "Random_vs_Sorted_Performance.png", BitmapEncoder.BitmapFormat.PNG);
        } catch (IOException e) {
            e.printStackTrace();
        }
        new SwingWrapper(chart).displayChart();
    }


    private static double[] toDoubleArray(int[] array) {
        double[] doubleArray = new double[array.length];
        for (int i = 0; i < array.length; i++) {
            doubleArray[i] = array[i];
        }
        return doubleArray;
    }





    public static void reverseArray(int[] array) {
        int start = 0;
        int end = array.length - 1;
        while (start < end) {
            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;
            start++;
            end--;
        }
    }


    public static String getAlgorithmName(int index) {
        String[] algorithms = {"CombSort", "InsertionSort", "ShakerSort", "ShellSort", "RadixSort"};
        return algorithms[index];
    }
}
