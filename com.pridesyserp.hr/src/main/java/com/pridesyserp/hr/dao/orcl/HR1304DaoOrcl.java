/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1304Dao;
import com.pridesyserp.hr.dto.HR1304Dto;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import com.pridesyserp.hr.jpa.entity.HrTransfer;

import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HR1304DaoOrcl implements HR1304Dao {

	private final NamedParameterJdbcTemplate db;
	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public HR1304DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public Map createLoanLimitCal(HR1304Dto data) {

		Map<String, Object> param = new HashMap();

		param.put("P_LOAN_LIMIT_CAL_NO", data.LOAN_LIMIT_CAL_NO);

		Map result = spRepo.callProcedure(null, "PS_HR1304_LOAN_LIMIT_CAL", param);
		return result;

	}

	@Override
	public Map<String, Object> savePromotion(List<HrTransfer> dataList) {
		Map<String, Object> resultMap = new HashMap<>();
		List<Map<String, Object>> failedList = new ArrayList<>();
		List<HrTransfer> successEmpList = new ArrayList<>();

		for (HrTransfer data : dataList) {
			Map<String, Object> param = new HashMap<>();
			Map<String, Object> errorData = new HashMap<>();

			if (data.ACTUAL_INCR_ON != null) {
				data.ACTUAL_INCR_ON = data.ACTUAL_INCR_ON.substring(0, 1);
			}

			if (data.TRANSFER_DATE == null) {
				throw new IllegalArgumentException("TRANSFER_DATE is required.");
			}

			if (data.NEXT_INC_DATE == null) { /* Added 1 year next */
				long transferDateMillis = data.TRANSFER_DATE.getTime();
				long nextTransferDateMillis = transferDateMillis + (365L * 24 * 60 * 60 * 1000);
				data.NEXT_INC_DATE = new Date(nextTransferDateMillis);
			}

			if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
				param.put("P_TRANSFER_NO", null);
				param.put("P_EMP_NO", data.EMP_NO);
				param.put("P_TRANSFER_TYPE", data.TRANSFER_TYPE);
				param.put("P_TRANSFER_DATE", new java.sql.Date(data.TRANSFER_DATE.getTime()));
				param.put("P_NEW_COMPANY_NO", data.NEW_COMPANY_NO);
				param.put("P_NEW_HR_TYPE", data.NEW_HR_TYPE_NO);
				param.put("P_NEW_EMP_TYPE", data.NEW_EMP_TYPE);
				param.put("P_NEW_JOBTYPE_NO", data.NEW_JOBTYPE_NO);
				param.put("P_NEW_BUNO", data.NEW_BUNO);
				param.put("P_NEW_LINE_NO", data.NEW_LINE_NO);
				param.put("P_CHK_LINE", data.CHK_NO_LINE);
				param.put("P_NEW_JOBLOC_NO", data.NEW_JOBLOC_NO);
				param.put("P_NEW_DEFAULT_SHIFT_NO", data.NEW_DEFAULT_SHIFT_NO);
				param.put("P_NEWJOBTITLE", data.NEWJOBTITLE);
				param.put("P_NEW_SCALE_NO", data.NEW_SCALE_NO);
				param.put("P_OLD_BASIC", data.OLD_BASIC);
				param.put("P_NEW_BASIC", data.NEW_BASIC);
				param.put("P_OLD_GROSS", data.OLD_GROSS);
				param.put("P_NEW_GROSS", data.NEW_GROSS);
				param.put("P_ACTUAL_INCR_ON", data.ACTUAL_INCR_ON);
				param.put("P_INCR_AMT", data.INCR_AMT);
				param.put("P_REMARKS", data.REMARKS);
				param.put("P_PIECE_RATE", data.NEW_PIECE_RATE);
				param.put("P_ADD_TITILE_NO", data.NEW_ADD_TITILE_NO);
				param.put("P_TRANSFER_REQ_NO", null);
				param.put("P_NEXT_INC_DATE", data.NEXT_INC_DATE);

				try {
					Map<String, Object> result = spRepo.callProcedure("K_HR_TRN_PRO_INC", "P_PROMOTION_INSERT", param);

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
					Map<String, Object> result = spRepo.callProcedure("K_HR_TRN_PRO_INC", "P_PROMOTION_DELETE", param);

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

		return resultMap;
	}

	private String extractUserMessage(String fullMessage) {
		if (fullMessage.contains("ORA-20900")) {
			int startIndex = fullMessage.indexOf("ORA-20900:");
			int endIndex = fullMessage.indexOf("\n", startIndex);
			if (startIndex != -1 && endIndex != -1) {
				return fullMessage.substring(startIndex + "ORA-20900:".length(), endIndex).trim();
			}
		}
		return "An error occurred while processing the Promotion data.";
	}

	@Override
	public AppResponse calcMassPromotion(List<HrTransfer> dataList) throws Exception {
		if (dataList == null || dataList.isEmpty()) {
			return AppResponse.build(HttpStatus.BAD_REQUEST).body("Data list is empty or null");
		}

		List<HrTransfer> returnList = new ArrayList<>();

		for (HrTransfer data : dataList) {
			if (data.TRANSFER_DATE != null && data.TRANSFER_TYPE != null && data.ACTUAL_INCR_ON != null) {
				Map<String, Object> param = new HashMap<>();

				if (data.ACTUAL_INCR_ON != null) {
					data.ACTUAL_INCR_ON = data.ACTUAL_INCR_ON.substring(0, 1);
				}

				param.put("P_EMP_NO", data.EMP_NO);
				param.put("P_TRANSFER_DATE", new java.sql.Date(data.TRANSFER_DATE.getTime()));
				param.put("P_TRANSFER_TYPE", data.TRANSFER_TYPE);
				param.put("P_NEWJOBTITLE_NO", data.NEWJOBTITLE);
				param.put("P_NEW_SCALE_NO", data.NEW_SCALE_NO);
				param.put("P_NEW_JOBTYPE_NO", data.NEW_JOBTYPE_NO);
				param.put("P_ACTUAL_INCR_ON", data.ACTUAL_INCR_ON);
				param.put("P_INCR_AMT", data.INCR_AMT);
				param.put("P_NEW_COMPANY_NO", data.NEW_COMPANY_NO);
				param.put("P_JOBTYPE_NO", data.OLD_JOBTYPE_NO);
				param.put("P_COMPANY_NO", data.COMPANY_NO);
				param.put("G_COMPANY_NO", auth.getCompanyNo());
				param.put("G_USER_NO", auth.getUserNo());

				try {
					param = spRepo.callProcedure("PG_HR1304_PROMOTION_CALC", param);

					if (param.get("P_OUT_CODE") != null && param.get("P_OUT_CODE").toString().equals("001")) {
						data = setOutputForHrTransfer(data, param);
					}

				} catch (UncategorizedSQLException e) {
					SQLException sqlEx = (SQLException) e.getCause();
					String errorMessage = extractUserMessage(sqlEx.getMessage());
					throw new UncategorizedSQLException(errorMessage, errorMessage, sqlEx);
				} catch (Exception e) {
					SQLException sqlEx = (SQLException) e.getCause();
					String errorMessage = extractUserMessage(sqlEx.getMessage());
					throw new Exception(errorMessage);
				}
			}

			returnList.add(data);
		}

		return AppResponse.build(HttpStatus.OK).body(returnList);
	}

	public HrTransfer setOutputForHrTransfer(HrTransfer entity, Map<String, Object> result) {

		if (result.get("P_OLD_BASIC") != null) {
			String oldBasic = result.get("P_OLD_BASIC").toString();
			entity.OLD_BASIC = Double.parseDouble(oldBasic);
		}
		if (result.get("P_OLD_GROSS") != null) {
			String oldGross = result.get("P_OLD_GROSS").toString();
			entity.OLD_GROSS = Double.parseDouble(oldGross);
		}
		if (result.get("P_BASIC_NEW") != null) {
			String newBasic = result.get("P_BASIC_NEW").toString();
			entity.NEW_BASIC = Double.parseDouble(newBasic);
		}
		if (result.get("P_GROSS_NEW") != null) {
			String newGross = result.get("P_GROSS_NEW").toString();
			entity.NEW_GROSS = Double.parseDouble(newGross);
		}
		if (result.get("P_OUT_ACTUAL_INCR_AMT") != null) {
			String aiAmt = result.get("P_OUT_ACTUAL_INCR_AMT").toString();
			entity.INCR_AMT = Double.parseDouble(aiAmt);
		}

		return entity;
	}

}
