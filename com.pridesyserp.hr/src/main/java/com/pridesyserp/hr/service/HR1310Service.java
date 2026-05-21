/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dto.Hr1027MassDto;
import com.pridesyserp.hr.jpa.entity.HrEarnLeaveException;
import com.pridesyserp.hr.jpa.entity.HrEarnLeaveExceptionMst;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.repo.HrEarnLeaveExceptionMstRepo;
import com.pridesyserp.hr.jpa.repo.HrEarnLeaveExceptionRepo;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;

import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author Md. Meher Dewan created on 08 July 2025
 */

@Service
@RequiredArgsConstructor
public class HR1310Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final HrEarnLeaveExceptionMstRepo masterRepo;
	private final HrEarnLeaveExceptionRepo dtlRepo;
	private final HrEmpRepo hrEmpRepo;
	private final SpRepo spRepo;

	@Transactional
	public AppResponse saveEarnLeaveException(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, HrEarnLeaveExceptionMst.class);

		ObjectMapper objectMapper = new ObjectMapper();
		HrEarnLeaveExceptionMst master = objectMapper.convertValue(masterData, HrEarnLeaveExceptionMst.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HrEarnLeaveExceptionMst.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrEarnLeaveExceptionMst.class,
					masterData);
			message = "Data Updated";
		}

		if (request.get("HR_EARN_LEAVE_EXCEPTION") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("HR_EARN_LEAVE_EXCEPTION"), HrEarnLeaveException.class);

			request.put("HR_EARN_LEAVE_EXCEPTION", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	public Map getEmpDataExcelInfo(List<String> jsonData) {
		Map<String, Object> param = new HashMap();

		param.put("P_JSON_DATA", jsonData);
		Map result = null;
		try {
			result = spRepo.callProcedure(null, "PG_HR1310EARN_LEAVEDAYADJUST_EXCEL", param);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public List<String> convertExcelToJson(MultipartFile file) throws IOException {
		List<String> dataList = new ArrayList<>();

		Workbook workbook = new XSSFWorkbook(file.getInputStream());
		Sheet sheet = workbook.getSheetAt(0);

		Row headerRow = sheet.getRow(0);
		List<String> headers = new ArrayList<>();
		for (Cell cell : headerRow) {
			headers.add("\"" + cell.getStringCellValue() + "\"");
		}

		for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
			Row row = sheet.getRow(i);
			Map<String, Object> rowData = new HashMap<>();
			String data = null;

			for (int j = 0; j < headers.size(); j++) {
				Cell cell = row.getCell(j);
				if (cell != null) {
					String cellValue = getCellValue(cell);
					String headerText = headers.get(j).toString();
					if (headerText.equalsIgnoreCase("\"EMP_ID\"")) {
						data = "{" + headerText + ":" + "\"" + cellValue + "\"";
						dataList.add(data);
					}
					if (headerText.equalsIgnoreCase("\"REMARKS\"")) {
						data = "" + headerText + ":" + "\"" + cellValue + "\"";
						dataList.add(data);
					}
					if (headerText.equalsIgnoreCase("\"EARN_DAY\"")) {
						data = "" + headerText + ":" + "\"" + cellValue + "\"}";
						dataList.add(data);
					}

				} else {
					data = headers.get(j) + ":\"\"";
					dataList.add(data);
				}

			}
		}

		workbook.close();

		return dataList;
	}

	private String getCellValue(Cell cell) {
		switch (cell.getCellType()) {
		case STRING:
			return cell.getStringCellValue();
		case NUMERIC:
			if (DateUtil.isCellDateFormatted(cell)) {
				return cell.getDateCellValue().toString();
			} else {
				double value = cell.getNumericCellValue();
				if (value == (long) value) {
					return String.valueOf((long) value);
				} else {
					return String.valueOf(value);
				}
			}
		case BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue());
		case BLANK:
			return "";
		default:
			return cell.toString();
		}
	}

}
