package com.kevin.utils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelExport {

    /**
     * 使用 XSSFWorkbook（適合 <5k 筆資料）匯出到檔案系統
     */
    public static void exportToFileSimple(List<List<String>> data, String filePath) throws Exception {
        // 1. 建立 Workbook
        Workbook wb = new XSSFWorkbook();
        try {
            createSheetWithData(wb, "Sheet1", data);
            // 2. 寫出到硬碟
            try (OutputStream out = new FileOutputStream(new File(filePath))) {
                wb.write(out);
            }
        } finally {
            wb.close();
        }
        System.out.println("已匯出至 " + filePath);
    }

    /**
     * 使用 SXSSFWorkbook（適合大量資料）匯出到檔案系統
     * windowSize 表示在記憶體中保留的列數，其它會 flush 到臨時檔
     */
    public static void exportToFileStreaming(List<List<String>> data, String filePath, int windowSize) throws Exception {
        SXSSFWorkbook wb = new SXSSFWorkbook(windowSize);
        try {
            createSheetWithData(wb, "BigData", data);
            try (OutputStream out = new FileOutputStream(new File(filePath))) {
                wb.write(out);
            }
        } finally {
            // 清理 POI 的臨時檔
            wb.dispose();
            wb.close();
        }
        System.out.println("已匯出至 " + filePath);
    }

    /**
     * （選用）在 Servlet 中直接把 XLSX 寫到 HttpServletResponse，
     * 讓使用者以檔案下載方式接收
     */
    public static void exportToResponse(List<List<String>> data, javax.servlet.http.HttpServletResponse resp) throws Exception {
        resp.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        resp.setHeader("Content-Disposition", "attachment; filename=\"export.xlsx\"");
        try (Workbook wb = new XSSFWorkbook();
             OutputStream out = resp.getOutputStream()) {
            createSheetWithData(wb, "Sheet1", data);
            wb.write(out);
        }
    }

    /**
     * 工具方法：把二維資料寫入一個 Sheet 中，並自動調整欄寬
     */
    private static void createSheetWithData(Workbook wb, String sheetName, List<List<String>> data) {
        Sheet sheet = wb.createSheet(sheetName);
        // 填資料
        for (int r = 0; r < data.size(); r++) {
            Row row = sheet.createRow(r);
            List<String> rowData = data.get(r);
            for (int c = 0; c < rowData.size(); c++) {
                row.createCell(c).setCellValue(rowData.get(c));
            }
        }
        // 自動調整欄寬
        if (!data.isEmpty()) {
            int cols = data.get(0).size();
            for (int c = 0; c < cols; c++) {
                sheet.autoSizeColumn(c);
            }
        }
    }

    // 範例 main()，示範如何在一般 Java 程式裡呼叫
    public static void main(String[] args) throws Exception {
    	
    	List<List<String>> data = new ArrayList<>();
    	List<String> line =  List.of("原廠型號", "原廠料號", "展碁料號");
    	data.add(line);
    	int model = 1;
    	int part = 123;
    	int itemNo = 662;
    	for (int i = 0 ;i<50;i++) {
    		line = List.of("產品"+model,"料號" + part, "0131.A0"+itemNo+".133");
    		data.add(line);
    		model++; 
    		line = List.of("產品"+model,"料號" + part , "0131.A0"+itemNo+".133");
    		data.add(line);
    		model++; 
    		part++;
    		line = List.of("產品"+model,"料號" + part, "0131.A0"+itemNo+".133");
    		data.add(line);
    		model++; 
    		line = List.of("產品"+model,"料號" + part , "0131.A0"+itemNo+".133");
    		data.add(line);
    		model++; 
    		line = List.of("產品"+model,"料號" + part, "0131.A0"+itemNo+".133");
    		data.add(line);
    		model++; 
    		line = List.of("產品"+model,"料號" + part, "0131.A0"+itemNo+".133");
    		data.add(line);
    		model++; 
    		part ++;
    		line = List.of("產品"+model,"料號" + part , "0131.A0"+itemNo+".133");
    		data.add(line);
    		model++; 
    		line = List.of("產品"+model,"料號" + part, "0131.A0"+itemNo+".133");
    		data.add(line);
    		model++; 
    		line = List.of("產品"+model,"料號" + part, "0131.A0"+itemNo+".133");
    		data.add(line);
    		model++; 
    		itemNo++;
    		part++;
    	}
    	
        // 簡單模式
        exportToFileSimple(data, "D:/temp/output-simple.xlsx");
//        // 流模式 (windowSize=100)
//        exportToFileStreaming(data, "output-streaming.xlsx", 100);
    }
}
