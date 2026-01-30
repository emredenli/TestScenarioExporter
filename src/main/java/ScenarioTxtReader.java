import java.io.*;
import java.nio.charset.StandardCharsets;

public class ScenarioTxtReader {

    public static String readFromResources(String fileName) {

        StringBuilder sb = new StringBuilder();

        try (InputStream is =
                     ScenarioTxtReader.class
                             .getClassLoader()
                             .getResourceAsStream(fileName)) {

            if (is == null) {
                throw new RuntimeException("Dosya bulunamadı: " + fileName);
            }

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(is, StandardCharsets.UTF_8)
                    );

            String line;
            while ((line = reader.readLine()) != null) {

                // 🔴 Tags satırını yoksay
                if (line.trim().startsWith("Tags:")) {
                    continue;
                }

                sb.append(line).append("\n");
            }

        } catch (IOException e) {
            throw new RuntimeException("Scenario txt okunamadı", e);
        }

        return sb.toString();
    }
}
