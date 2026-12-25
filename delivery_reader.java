import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Safely reads fictional delivery records in id,item,quantity format.
 * Compile: javac invalid_quantity_exception.java delivery_reader.java
 * Run:     java DeliveryReader
 *          java DeliveryReader missing.txt
 */
class DeliveryReader {
    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "deliveries.txt";
        System.out.println("Reading " + fileName + " (fictional practice data)");

        final List<String> lines;
        try {
            lines = Files.readAllLines(Path.of(fileName));
        } catch (IOException e) {
            System.out.println("Sorry, the file '" + fileName
                    + "' could not be opened. Check the file name and try again.");
            return;
        }

        int acceptedCount = 0;
        int totalQuantity = 0;
        List<String> rejected = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {
            int lineNumber = i + 1;
            String line = lines.get(i).trim();

            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }

            try {
                int quantity = parseQuantity(line, lineNumber);
                acceptedCount++;
                totalQuantity += quantity;
                System.out.println("ACCEPTED line " + lineNumber + ": " + line);
            } catch (NumberFormatException e) {
                rejected.add("REJECTED line " + lineNumber
                        + ": quantity is not a whole number");
            } catch (InvalidQuantityException e) {
                rejected.add("REJECTED line " + lineNumber + ": " + e.getMessage());
            } catch (IllegalArgumentException e) {
                rejected.add("REJECTED line " + lineNumber + ": " + e.getMessage());
            }
        }

        System.out.println();
        System.out.println("Accepted lines: " + acceptedCount);
        System.out.println("Total accepted quantity: " + totalQuantity);
        System.out.println("Rejected lines: " + rejected.size());
        for (String reason : rejected) {
            System.out.println(reason);
        }
    }

    static int parseQuantity(String line, int lineNumber)
            throws InvalidQuantityException {
        String[] fields = line.split(",", -1);
        if (fields.length != 3) {
            throw new IllegalArgumentException("expected exactly 3 fields: id,item,quantity");
        }

        String id = fields[0].trim();
        String item = fields[1].trim();
        String quantityText = fields[2].trim();
        if (id.isEmpty() || item.isEmpty() || quantityText.isEmpty()) {
            throw new IllegalArgumentException("one or more fields are missing");
        }

        int quantity = Integer.parseInt(quantityText);
        if (quantity <= 0) {
            throw new InvalidQuantityException(lineNumber, quantity);
        }
        return quantity;
    }
}
