package com.psipl.excel;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.psipl.DTO.DepartmentwiseDTO;
import com.psipl.DTO.JobDetailDTO;

public class WriteExcelFile {


	private static XSSFCellStyle getHeaderStyle(XSSFWorkbook wb) {
		XSSFCellStyle style = wb.createCellStyle();
		XSSFFont font = wb.createFont();
		font.setBold(true);
		style.setFont(font);
		style.setAlignment(HorizontalAlignment.CENTER);
		style.setVerticalAlignment(VerticalAlignment.CENTER);
		return style;
	}

	public static String writeExcelJobDetailList(List<JobDetailDTO> list, HttpServletResponse response,
			String fileName) {
		try {
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=" + fileName + ".xlsx");
			String excelFileNameReturn = fileName + ".xlsx";
			String sheetName = "Job Detail List";

			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet = wb.createSheet(sheetName);

			// Define your column headers matching the JobDetailDTO fields
			String[] headers = new String[] { "Sr. No.", "Job ID", "Requisition No.", "Client Name",
					"Job Category Name", "Sub Category", "Quantity", "Job Given Date", "Expected Delivery Date",
					"Job Status", "Hold Reason", "Sale Person" };

			XSSFRow headerRow = sheet.createRow(0);
			for (int i = 0; i < headers.length; ++i) {
				XSSFCell cell = headerRow.createCell(i);
				cell.setCellValue(headers[i]);
				cell.setCellStyle(getHeaderStyle(wb));
			}

			// SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy", java.util.Locale.ENGLISH);

			for (int r = 0; list != null && r < list.size(); ++r) {
				JobDetailDTO job = list.get(r);
				XSSFRow row = sheet.createRow(r + 1);

				row.createCell(0).setCellValue((double) (r + 1));
				row.createCell(1).setCellValue(job.getJobId() != null ? job.getJobId() : 0);
				row.createCell(2).setCellValue(job.getRequisitionSlipNo() != null ? job.getRequisitionSlipNo() : 0);
				row.createCell(3).setCellValue(job.getClientName() != null ? job.getClientName() : "");
				row.createCell(4).setCellValue(job.getJobCategoryName() != null ? job.getJobCategoryName() : "");
				row.createCell(5).setCellValue(job.getSubCategory() != null ? job.getSubCategory() : "");
				row.createCell(6).setCellValue(job.getQuantity() != null ? job.getQuantity() : 0);
//				row.createCell(9).setCellValue(
//						job.getJobGivenDateTime() != null ? dateFormat.format(job.getJobGivenDateTime()) : "");
//				row.createCell(10).setCellValue(
//						job.getExpectedDeliveyDate() != null ? dateFormat.format(job.getExpectedDeliveyDate()) : "");

				row.createCell(7).setCellValue(
						job.getJobGivenDateTime() != null ? dateFormat.format(job.getJobGivenDateTime()) : "");
				row.createCell(8).setCellValue(
						job.getExpectedDeliveyDate() != null ? dateFormat.format(job.getExpectedDeliveyDate()) : "");

				row.createCell(9).setCellValue(job.getJobStatus() != null ? job.getJobStatus() : "");

				row.createCell(10).setCellValue(job.getHoldReason() != null ? job.getHoldReason() : "");
				row.createCell(11).setCellValue(job.getSalesUserName() != null ? job.getSalesUserName() : "");
			}

			// Auto-size columns for clean layout
			for (int i = 0; i < headers.length; ++i) {
				sheet.autoSizeColumn(i);
			}

			wb.write(response.getOutputStream());
			wb.close();
			return excelFileNameReturn;
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public static String writeExcelDepartmentwiseList(List<DepartmentwiseDTO> list, HttpServletResponse response,
	        String fileName) {
	    try {
	        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
	        response.setHeader("Content-Disposition", "attachment; filename=" + fileName + ".xlsx");
	        String excelFileNameReturn = fileName + ".xlsx";
	        String sheetName = "Department-wise Planning";

	        XSSFWorkbook wb = new XSSFWorkbook();
	        XSSFSheet sheet = wb.createSheet(sheetName);

	        // Define your column headers matching the DepartmentwiseDTO fields & 2nd table columns
	        String[] headers = new String[] { 
	            "Sr.No", "Job ID", "RequisitionSlipNo", "Job Category Name", 
	            "Job Sub Category", "Client Name", "Quantity", "Process Name", 
	            "Sub Process Name", "Machine Name", "Start Date", "End Date", 
	            "Pending Qty", "Requistion Print" 
	        };

	        XSSFRow headerRow = sheet.createRow(0);
	        for (int i = 0; i < headers.length; ++i) {
	            XSSFCell cell = headerRow.createCell(i);
	            cell.setCellValue(headers[i]);
	            cell.setCellStyle(getHeaderStyle(wb)); // Uses your existing header style function
	        }

	        for (int r = 0; list != null && r < list.size(); ++r) {
	            DepartmentwiseDTO plan = list.get(r);
	            XSSFRow row = sheet.createRow(r + 1);

	            row.createCell(0).setCellValue(plan.getSerialNo() != null ? plan.getSerialNo() : (r + 1));
	            row.createCell(1).setCellValue(plan.getJobId() != null ? plan.getJobId() : 0);
	            row.createCell(2).setCellValue(plan.getRequisitionSlipNo() != null ? plan.getRequisitionSlipNo() : 0);
	            row.createCell(3).setCellValue(plan.getJobCategoryName() != null ? plan.getJobCategoryName() : "");
	            row.createCell(4).setCellValue(plan.getJobSubCategory() != null ? plan.getJobSubCategory() : "");
	            row.createCell(5).setCellValue(plan.getClientName() != null ? plan.getClientName() : "");
	            row.createCell(6).setCellValue(plan.getQuantity() != null ? plan.getQuantity() : 0);
	            row.createCell(7).setCellValue(plan.getProcessName() != null ? plan.getProcessName() : "");
	            row.createCell(8).setCellValue(plan.getSubProcessName() != null ? plan.getSubProcessName() : "");
	            row.createCell(9).setCellValue(plan.getMachineName() != null ? plan.getMachineName() : "");
	            row.createCell(10).setCellValue(plan.getPlanDate() != null ? plan.getPlanDate() : "");
	            row.createCell(11).setCellValue(plan.getPlanDate() != null ? plan.getPlanDate() : "");
	            row.createCell(12).setCellValue(plan.getPlanQuantity() != null ? plan.getPlanQuantity() : 0);
	            row.createCell(13).setCellValue(""); // Requisition Print (usually left blank or handled textually for Excel)
	        }

	        // Auto-size columns for clean layout
	        for (int i = 0; i < headers.length; ++i) {
	            sheet.autoSizeColumn(i);
	        }

	        wb.write(response.getOutputStream());
	        wb.close();
	        return excelFileNameReturn;
	    } catch (IOException e) {
	        e.printStackTrace();
	        return null;
	    }
	}

}