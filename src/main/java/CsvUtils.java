import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class CsvUtils {

    private static final String FILE_PATH = "src/test/resources/DataRules.csv";
    public static String printRowsIfYContains(String searchValue) {
        String value = searchValue.trim();
        String valueId = null;
        String id ;
        String text ;

        try {
            List<String> lines = Files.readAllLines(Paths.get(FILE_PATH));

            // Header satırını atla
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i);
                String[] values = line.split(",");

                if (values.length < 2) {
                    continue;
                }

                id = values[0].trim();
                text = values[1].trim();

                if (text.contains(value)) {
                    //System.out.println("id= " + id + ", value= " + text);
                    valueId = id;
                    break;
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("CSV okunurken hata oluştu", e);
        }

        return valueId;
    }
}
