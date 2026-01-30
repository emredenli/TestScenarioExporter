import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

public class AzureTestCaseExcelWriter {
    private static final String AREA_PATH = "DPnS - Plan 2 Delivery\\Advanced Production Planning";
    private static final String ASSIGNED_TO = "Emre Denli (PARTNER)";

    public static void writeMultipleScenarios(
            String excelPath,
            String allScenariosText
    ) {

        try {
            File file = new File(excelPath);
            Workbook workbook;
            Sheet sheet;

            if (file.exists()) {
                try (FileInputStream fis = new FileInputStream(file)) {
                    workbook = new XSSFWorkbook(fis);
                }
                sheet = workbook.getSheetAt(0);
            } else {
                workbook = new XSSFWorkbook();
                sheet = workbook.createSheet("Test Cases");

                // HEADER OLUŞTUR
                Row headerRow = sheet.createRow(0);
                headerRow.createCell(0).setCellValue("ID");
                headerRow.createCell(1).setCellValue("Work Item Type");
                headerRow.createCell(2).setCellValue("Title");
                headerRow.createCell(3).setCellValue("Test Step");
                headerRow.createCell(4).setCellValue("Step Action");
                headerRow.createCell(5).setCellValue("Step Expected");
                headerRow.createCell(6).setCellValue("Area Path");
                headerRow.createCell(7).setCellValue("Assigned To");
                headerRow.createCell(8).setCellValue("State");
            }

            int rowIndex = sheet.getLastRowNum() + 1;

            String[] lines = allScenariosText.split("\n");

            String currentTitle = null;
            List<String> currentSteps = new ArrayList<>();
            boolean collectingSteps = false;

            for (int i = 0; i < lines.length; i++) {

                String line = lines[i].trim().replace("*", "");

                // 🔴 TAGS SATIRINI VE COMMENT SATIRI YOK SAY
                if (line.startsWith("Tags:") || line.startsWith("//")) {
                    continue;
                }

                // 🔹 AYIRICI
                if (line.contains("------------")) {
                    // Title bir önceki, Tags olmayan satırdır
                    for (int j = i - 1; j >= 0; j--) {
                        String possibleTitle = lines[j].trim();
                        if (!possibleTitle.isEmpty() && !possibleTitle.startsWith("Tags:")) {
                            currentTitle = possibleTitle;
                            break;
                        }
                    }
                    collectingSteps = true;
                    continue;
                }

                // 🔹 SENARYO BİTİŞ KONTROLÜ
                boolean isLastLine = (i == lines.length - 1);
                boolean nextIsSeparator = !isLastLine &&
                        lines[i + 1].trim().contains("------------");

                // 🔹 STEP TOPLA
                if (collectingSteps && !line.isEmpty() && !nextIsSeparator) {
                    currentSteps.add(line);
                }

                if (currentTitle != null && (isLastLine || nextIsSeparator)) {

                    // =====================
                    // TITLE SATIRI
                    // =====================
                    Row titleRow = sheet.createRow(rowIndex++);
                    titleRow.createCell(1).setCellValue("Test Case");
                    titleRow.createCell(2).setCellValue(currentTitle);
                    titleRow.createCell(6).setCellValue(AREA_PATH);
                    titleRow.createCell(7).setCellValue(ASSIGNED_TO);
                    titleRow.createCell(8).setCellValue("Design");

                    // =====================
                    // STEP SATIRLARI
                    // =====================
                    int stepNo = 1;
                    for (String step : currentSteps) {

                        Row stepRow = sheet.createRow(rowIndex++);
                        stepRow.createCell(3).setCellValue(stepNo++);

                        String id = CsvUtils.printRowsIfYContains(step);
                        if(id != null){
                            stepRow.createCell(0).setCellValue(id);
                            stepRow.createCell(1).setCellValue("Shared Steps");
                        }

                        stepRow.createCell(4).setCellValue(step);
                    }

                    // RESET
                    currentTitle = null;
                    currentSteps.clear();
                    collectingSteps = false;
                }
            }

            try (FileOutputStream fos = new FileOutputStream(file)) {
                workbook.write(fos);
            }
            workbook.close();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Excel'e test case yazılamadı", e);
        }
    }
}