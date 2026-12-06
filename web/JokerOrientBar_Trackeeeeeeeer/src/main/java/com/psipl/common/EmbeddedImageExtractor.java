package com.psipl.common;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmbeddedImageExtractor {
    private static final DataFormatter dataFormatter = new DataFormatter();

    public static void main(String[] args) {
        String excelFilePath = "C:\\Users\\pdsys6\\Desktop\\images\\Part 3 _ SEM6 DATA STATE AND PRIVATE.xlsx";
        String outputDir = "C:\\Users\\pdsys6\\Desktop\\Images";

        try {
            Path outputFolderPath = Paths.get(outputDir);
            if (!Files.exists(outputFolderPath)) {
                Files.createDirectories(outputFolderPath);
            }

            FileInputStream fis = new FileInputStream(new File(excelFilePath));
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheetAt(0);

            // Step 1: Map row numbers to Roll Numbers from Column B (Index 1)
            Map<Integer, String> rowToRollNoMap = new HashMap<>();
            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Skip header row
                
                Cell rollCell = row.getCell(1); // Column B
                if (rollCell != null) {
                    String rollNo = dataFormatter.formatCellValue(rollCell).trim();
                    if (!rollNo.isEmpty()) {
                        // Sanitize roll number for file naming
                        rollNo = rollNo.replaceAll("[^a-zA-Z0-9_-]", "_");
                        rowToRollNoMap.put(row.getRowNum(), rollNo);
                    }
                }
            }

            // Step 2: Extract embedded pictures and map them to their corresponding row/roll number
            XSSFDrawing drawing = sheet.getDrawingPatriarch();
            if (drawing == null) {
                System.out.println("No drawing/images found on this sheet.");
                workbook.close();
                fis.close();
                return;
            }

            int successCount = 0;
            List<XSSFShape> shapes = drawing.getShapes();
            for (XSSFShape shape : shapes) {
                if (shape instanceof XSSFPicture) {
                    XSSFPicture picture = (XSSFPicture) shape;
                    XSSFClientAnchor anchor = picture.getClientAnchor();
                    
                    if (anchor != null) {
                        int rowIndex = anchor.getRow1(); // Get the starting row of the image
                        
                        // Check if this row has a mapped Roll Number (Column B)
                        if (rowToRollNoMap.containsKey(rowIndex)) {
                            String rollNo = rowToRollNoMap.get(rowIndex);
                            PictureData pictData = picture.getPictureData();
                            String ext = pictData.suggestFileExtension();
                            byte[] data = pictData.getData();

                            String fileName = rollNo + "." + ext;
                            File outputFile = outputFolderPath.resolve(fileName).toFile();

                            try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                                fos.write(data);
                                successCount++;
                            } catch (IOException e) {
                                System.out.println("Failed to save image for ROLL " + rollNo + ": " + e.getMessage());
                            }
                        }
                    }
                }
            }

            workbook.close();
            fis.close();
            System.out.println("Processing complete! Successfully extracted and saved " + successCount + " embedded images to: " + outputDir);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}