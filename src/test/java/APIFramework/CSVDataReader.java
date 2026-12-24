package APIFramework;

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.util.List;

public class CSVDataReader {

    public static List<String[]> readCSV(String filePath)
            throws Exception {

        try (CSVReader reader =
                     new CSVReader(new FileReader(filePath))) {

            List<String[]> records = reader.readAll();

            // Remove header row
            records.remove(0);

            return records;
        }
    }
}