package costs;

import com.mycompany.homesmarttrack.SummaryDisplay;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Holds all the cost records and saves them to a file.
 *
 * @author Samuel Sharpe
 */
public class CostManager implements SummaryDisplay {

    public static final String FILE_NAME = "costs.txt";

    private ArrayList<CostRecord> records = new ArrayList<>();

    public void addRecord(CostRecord record) {
        records.add(record);
    }

    public ArrayList<CostRecord> getAllRecords() {
        return records;
    }

    // returns null if no record has that ID
    public CostRecord searchRecord(String recordId) {
        for (CostRecord record : records) {
            if (record.getRecordId().equalsIgnoreCase(recordId)) {
                return record;
            }
        }
        return null;
    }

    public boolean deleteRecord(String recordId) {
        CostRecord record = searchRecord(recordId);
        if (record == null) {
            return false;
        }
        records.remove(record);
        return true;
    }

    public double getTotalCost() {
        double total = 0;
        for (CostRecord record : records) {
            total = total + record.calculateCost();
        }
        return total;
    }

    // one record per line
    public void saveToFile(String fileName) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            for (CostRecord record : records) {
                writer.write(record.toFileString());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save the file");
        }
    }

    public void loadFromFile(String fileName) {
        records.clear();

        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();

            while (line != null) {
                String[] parts = line.split(",");

                if (parts.length == 5) {
                    String type = parts[0];
                    String id = parts[1];
                    String date = parts[2];
                    double kWh = Double.parseDouble(parts[3]);
                    double rate = Double.parseDouble(parts[4]);

                    if (type.equals("Monthly")) {
                        records.add(new MonthlyCost(id, date, kWh, rate));
                    } else {
                        records.add(new DailyCost(id, date, kWh, rate));
                    }
                }
                line = reader.readLine();
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Could not load the file");
        } catch (NumberFormatException e) {
            System.out.println("The file has a bad number in it");
        }
    }

    @Override
    public String getSummary() {
        return records.size() + " cost records, total €" + String.format("%.2f", getTotalCost());
    }
}
