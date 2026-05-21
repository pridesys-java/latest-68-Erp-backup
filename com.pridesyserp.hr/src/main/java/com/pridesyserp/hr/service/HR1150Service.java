/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.entity.HrEmppayroll;
import com.pridesyserp.hr.jpa.entity.HrLeaveopbal;
import com.pridesyserp.hr.jpa.entity.HrLeaveopbalMst;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
import com.pridesyserp.hr.jpa.repo.HrLeaveopbalMstRepo;
import com.pridesyserp.hr.jpa.repo.HrLeaveopbalRepo;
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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author LENOVO
 */
@Service
@RequiredArgsConstructor
public class HR1150Service {

	private final HrLeaveopbalMstRepo masterRepo;

	private final HrLeaveopbalRepo dtlRepo;

	private final ModelService modelService;

	private final HrEmpRepo hrEmpRepo;

	private final SpRepo spRepo;

	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveLeaveopbalMst(Map<String, Object> request) {
		Map<String, Object> masterData = modelService.filterByEntity(request, HrLeaveopbalMst.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HrLeaveopbalMst master = objectMapper.convertValue(masterData, HrLeaveopbalMst.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HrLeaveopbalMst.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrLeaveopbalMst.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					HrLeaveopbal.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(HrLeaveopbalMst master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);

			Long officeHour = dtlRepo.getOfficeHour();
			if (data.get("OPENING_DAYBAL") != null && officeHour != null) {
				Long openinDaybal = Long.parseLong(data.get("OPENING_DAYBAL").toString());
				Long obalHour = officeHour * openinDaybal;
				dtlData.put("OBAL_HOUR", obalHour);
			}

			HrLeaveopbal dtl = objectMapper.convertValue(dtlData, HrLeaveopbal.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.MST_TRAN_NO=master.MST_TRAN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("message", dtl.TRAN_NO + " inserted successfully!");

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				data.put("message", dtl.TRAN_NO + " updated successfully!");
				responseList.add(data);
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
				data.put("message", dtl.TRAN_NO + " deleted successfully!");
			}
		}

		return responseList;
	}

	@Transactional
	public boolean delete(Long mstNo) {
		dtlRepo.delete(mstNo);
		masterRepo.deleteById(mstNo);
		// MST_TRAN_NO
		return true;
	}

	public Map getEmpDataExcelInfo(List<String> jsonData) {
		Map<String, Object> param = new HashMap();

		param.put("P_JSON_DATA", jsonData);

		Map result = spRepo.callProcedure(null, "PG_HR1150_LEAVEOPBAL_XL", param);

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
					if (headerText.equalsIgnoreCase("\"OPN_BAL\"")) {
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
