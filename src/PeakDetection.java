import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PeakDetection {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> results = new ArrayList<>();
        double currentMax = Double.NEGATIVE_INFINITY;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }

            double value = Double.parseDouble(line.trim());
            if (value > currentMax) {
                currentMax = value;
            }
            results.add("{\"key\":[\"" + currentMax + "\"]}");
        }

        System.out.println("[" + String.join(",", results) + "]");
        scanner.close();
    }
}