import java.io.*;
import java.util.*;

public class CSVReader {
    public static int[] readFlowDurations(String filePath, int maxRows) throws IOException {
        List<Integer> durations = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filePath));

        String line;
        br.readLine();

        while ((line = br.readLine()) != null && durations.size() < maxRows) {
            String[] values = line.split(",");
            if (values.length >= 3) {
                try {
                    durations.add(Integer.parseInt(values[2]));
                } catch (NumberFormatException e) {
                    System.err.println("Hatalı veri: " + values[2]);
                }
            }
        }
        br.close();

        return durations.stream().mapToInt(i -> i).toArray();
    }
}