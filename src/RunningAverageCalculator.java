import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RunningAverageCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> results = new ArrayList<>();
        double sum = 0.0;
        int count = 0;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }

            double value = Double.parseDouble(line.trim());
            sum += value;
            count++;
            double average = sum / count;
            results.add("{\"key\":[\"" + average + "\"]}");
        }

        System.out.println("[" + String.join(",", results) + "]");
        scanner.close();
    }
}