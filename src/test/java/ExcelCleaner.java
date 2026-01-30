
public class ExcelCleaner {

    public static void main(String[] args) {
        // Excel dosya yolu
        String filePath = "C:\\Users\\testinium\\Desktop\\TestScenarioExporter\\excel-output\\TEST.xlsx";
        // Sheet adı
        String sheetName = "Test Cases";

        ExcelUtils.clearExcelDataExceptHeader(filePath, sheetName);
        System.out.println("Excel başarıyla temizlendi.");
    }

}
