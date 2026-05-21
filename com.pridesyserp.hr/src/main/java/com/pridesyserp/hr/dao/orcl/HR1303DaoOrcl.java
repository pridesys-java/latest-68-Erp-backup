/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1303Dao;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;
import java.sql.SQLException;

import org.springframework.http.HttpStatus;
import org.springframework.jdbc.UncategorizedSQLException;

@Repository
@RequiredArgsConstructor
public class HR1303DaoOrcl implements HR1303Dao {

	private final SpRepo spRepo;

	private final AuthService auth;

	@Override
	public AppResponse saveTransfer(List<HrTransfer> dataList) {

		Map<String, Object> param = new HashMap<>();
		Map<String, Object> resultMap = new HashMap<>();
		List<Map<String, Object>> failedList = new ArrayList<>();
		List<HrTransfer> successEmpList = new ArrayList<>();

		for (HrTransfer data : dataList) {
			Map<String, Object> errorData = new HashMap<>();

			if (data.SQL_STATE == Model.SQL_STATE_INSERT) {

				param.put("P_TRANSFER_NO", null);
				param.put("P_EMP_NO", data.EMP_NO);
				param.put("P_TRANSFER_TYPE", data.TRANSFER_TYPE);
				param.put("P_TRANSFER_DATE", new java.sql.Date(data.TRANSFER_DATE.getTime()));
				param.put("P_NEW_COMPANY_NO", data.NEW_COMPANY_NO);
				param.put("P_NEW_HR_TYPE", data.NEW_HR_TYPE);
				param.put("P_NEW_EMP_TYPE", data.NEW_EMP_TYPE);
				param.put("P_NEW_JOBTYPE_NO", data.NEW_JOBTYPE_NO);
				param.put("P_NEW_BUNO", data.NEW_BUNO);
				param.put("P_NEW_LINE_NO", data.NEW_LINE_NO);
				param.put("P_CHK_LINE", data.CHK_NO_LINE);
				param.put("P_NEW_JOBLOC_NO", data.NEW_JOBLOC_NO);
				param.put("P_NEW_DEFAULT_SHIFT_NO", data.NEW_DEFAULT_SHIFT_NO);
				param.put("P_REMARKS", data.REMARKS);
				param.put("P_PIECE_RATE", data.NEW_PIECE_RATE);
				param.put("P_ADD_TITILE_NO", data.NEW_ADD_TITILE_NO);
				param.put("P_TRANSFER_REQ_NO", null);

				try {
					Map<String, Object> result = spRepo.callProcedure("K_HR_TRN_PRO_INC", "P_TRANSFER_INSERT", param);

					if (result.get("P_SUCCESS_STAT") != null && result.get("P_SUCCESS_STAT").toString().equals("1")) {
						data.SQL_STATE = 2L;
						data.message = "Inserted";
						successEmpList.add(data);
					} else {
						errorData.put("EMP_ID", data.EMP_ID);
						errorData.put("message", "Procedure failed: Unexpected success status.");
						failedList.add(errorData);
					}
				} catch (UncategorizedSQLException ex) {
					SQLException sqlEx = (SQLException) ex.getCause();
					String errorMessage = extractUserMessage(sqlEx.getMessage());

					errorData.put("EMP_ID", data.EMP_ID);
					errorData.put("message", errorMessage);
					failedList.add(errorData);
				} catch (Exception e) {
					errorData.put("EMP_ID", data.EMP_ID);
					errorData.put("message", "Unexpected error: " + e.getMessage());
					failedList.add(errorData);
				}
			}

			if (data.SQL_STATE == Model.SQL_STATE_DELETE) {

				param.put("P_TRANSFER_NO", data.TRANSFER_NO);
				param.put("P_EMP_NO", data.EMP_NO);
				param.put("P_TRANSFER_TYPE", data.TRANSFER_TYPE);
				param.put("P_TRANSFER_DATE", new java.sql.Date(data.TRANSFER_DATE.getTime()));
				param.put("G_USER_NO", auth.getUserNo());
				param.put("G_COMPANY_NO", auth.getCompanyNo());
				param.put("P_TRANSFER_REQ_NO", null);

				try {
					Map<String, Object> result = spRepo.callProcedure("K_HR_TRN_PRO_INC", "P_TRANSFER_DELETE", param);

					if (result.get("P_SUCCESS_STAT") != null && result.get("P_SUCCESS_STAT").toString().equals("1")) {
						data.SQL_STATE = 2L;
						data.message = "Deleted";
						successEmpList.add(data);
					} else {
						errorData.put("EMP_ID", data.EMP_ID);
						errorData.put("message", "Procedure failed: Unexpected success status.");
						failedList.add(errorData);
					}
				} catch (UncategorizedSQLException ex) {
					SQLException sqlEx = (SQLException) ex.getCause();
					String errorMessage = extractUserMessage(sqlEx.getMessage());

					errorData.put("EMP_ID", data.EMP_ID);
					errorData.put("message", errorMessage);
					failedList.add(errorData);
				} catch (Exception e) {
					errorData.put("EMP_ID", data.EMP_ID);
					errorData.put("message", "Unexpected error: " + e.getMessage());
					failedList.add(errorData);
				}
			}

		}
		resultMap.put("failed", failedList);
	    resultMap.put("successEmp", successEmpList);

	    return AppResponse.build(HttpStatus.OK).body(resultMap);
	}

	private String extractUserMessage(String fullMessage) {
		if (fullMessage.contains("ORA-20900")) {
			int startIndex = fullMessage.indexOf("ORA-20900:");
			int endIndex = fullMessage.indexOf("\n", startIndex);
			if (startIndex != -1 && endIndex != -1) {
				return fullMessage.substring(startIndex + "ORA-20900:".length(), endIndex).trim();
			}
		}
		return "An error occurred while processing the increment data.";
	}

}