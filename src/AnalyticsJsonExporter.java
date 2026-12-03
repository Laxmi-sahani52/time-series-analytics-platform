import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AnalyticsJsonExporter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> results = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }

            String[] parts = line.split(",");
            String timestamp = parts[0].trim();
            String value = parts[1].trim();

            results.add("{\"key\":[\"{\\\"time\\\":" + timestamp + ", \\\"val\\\":" + value + "}\"]}");
        }

        System.out.println("[" + String.join(",", results) + "]");
        scanner.close();
    }
}