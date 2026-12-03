import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DataIngestion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> results = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.trim().isEmpty()) {
                results.add("{\"key\":[]}");
            } else {
                String[] parts = line.split(",");
                String timestamp = parts.length > 0 ? parts[0].trim() : "";
                String value = parts.length > 1 ? parts[1].trim() : "";
                results.add("{\"key\":[\"TS: " + timestamp + " | VAL: " + value + "\"]}");
            }
        }

        System.out.println("[" + String.join(",", results) + "]");
        scanner.close();
    }
}