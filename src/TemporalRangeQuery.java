import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TemporalRangeQuery {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> results = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }

            String[] parts = line.split(",");
            long timestamp = Long.parseLong(parts[0].trim());
            String value = parts[1].trim();
            long startRange = Long.parseLong(parts[2].trim());
            long endRange = Long.parseLong(parts[3].trim());

            if (timestamp >= startRange && timestamp <= endRange) {
                results.add("{\"key\":[\"" + value + "\"]}");
            } else {
                results.add("{\"key\":[]}");
            }
        }

        System.out.println("[" + String.join(",", results) + "]");
        scanner.close();
    }
}