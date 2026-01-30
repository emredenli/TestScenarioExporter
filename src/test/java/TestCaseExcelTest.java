import org.junit.jupiter.api.Test;

public class TestCaseExcelTest {

    private static final String EXCEL_PATH = "C:\\Users\\testinium\\Desktop\\TestScenarioExporter\\excel-output\\TEST.xlsx";
    private static final String ALLSCENARIOS_PATH = "scenarios.txt";

    @Test
    public void writeTestCasesFromTxt() {

        String allScenarios =
                ScenarioTxtReader.readFromResources(ALLSCENARIOS_PATH);

        AzureTestCaseExcelWriter.writeMultipleScenarios(
                EXCEL_PATH,
                allScenarios
        );
    }
}

