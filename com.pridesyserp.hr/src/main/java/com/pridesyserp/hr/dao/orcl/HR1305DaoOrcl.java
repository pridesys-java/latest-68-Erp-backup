/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1305Dao;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import lombok.RequiredArgsConstructor;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class HR1305DaoOrcl implements HR1305Dao {

	private final SpRepo spRepo;

	private final AuthService auth;

	@Override
	public AppResponse saveIncrement(List<HrIncrement> dataList) {
		Map<String, Object> resultMap = new HashMap<>();
		List<Map<String, Object>> failedList = new ArrayList<>();
		List<HrIncrement> successEmpList = new ArrayList<>();

		for (HrIncrement data : dataList) {
			Map<String, Object> param = new HashMap<>();
			Map<String, Object> errorData = new HashMap<>(); // New instance for each iteration

			if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
				param.put("P_INCREMENT_NO", null);
				param.put("P_EMP_NO", data.EMP_NO);
				param.put("P_INCREMENT_TYPE", data.INCREMENT_TYPE);
				param.put("P_INCREMENT_DATE", new java.sql.Date(data.INCREMENT_DATE.getTime()));
				param.put("P_OLD_BASIC", data.OLD_BASIC);
				param.put("P_NEW_BASIC", data.NEW_BASIC);
				param.put("P_OLD_GROSS", data.OLD_GROSS);
				param.put("P_NEW_GROSS", data.NEW_GROSS);
				param.put("P_ACTUAL_INCR_ON", data.ACTUAL_INCR_ON);
				param.put("P_ACTUAL_INCR_PER", data.ACTUAL_INCR_PER);
				param.put("P_ACTUAL_INCR_AMT", data.ACTUAL_INCR_AMT);
				param.put("P_INCREMENT_RULE_PER", null);
				param.put("P_INCREMENT_RULE_AMT", null);
				param.put("P_NEXT_INCREMENT_DATE", new java.sql.Date(data.NEXT_INCREMENT_DATE.getTime()));
				param.put("P_REMARKS", data.REMARKS);
				param.put("G_USER_NO", auth.getUserNo());
				param.put("G_COMPANY_NO", auth.getCompanyNo());
				param.put("P_INCREMENT_REQ_NO", null);

				try {
					Map<String, Object> result = spRepo.callProcedure("K_HR_TRN_PRO_INC", "P_INCREMENT_INSERT", param);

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

				param.put("P_INCREMENT_NO", data.INCREMENT_NO);
				param.put("P_EMP_NO", data.EMP_NO);
				param.put("P_INCREMENT_TYPE", data.INCREMENT_TYPE);
				param.put("P_INCREMENT_DATE", new java.sql.Date(data.INCREMENT_DATE.getTime()));
				param.put("G_USER_NO", auth.getUserNo());
				param.put("G_COMPANY_NO", auth.getCompanyNo());
				param.put("P_INCREMENT_REQ_NO", null);

				try {
					Map<String, Object> result = spRepo.callProcedure("K_HR_TRN_PRO_INC", "P_INCREMENT_DELETE", param);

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

	@Override
	public AppResponse calcMassIncrement(List<HrIncrement> dataList) {
		if (dataList == null || dataList.isEmpty()) {
			return AppResponse.build(HttpStatus.BAD_REQUEST).body("Data list is empty or null");
		}

		List<HrIncrement> returnList = new ArrayList<>();

		for (HrIncrement data : dataList) {
			if (data.INCREMENT_DATE != null && data.INCREMENT_TYPE != null && data.ACTUAL_INCR_ON != null) {
				Map<String, Object> param = new HashMap<>();

				param.put("P_EMP_NO", data.EMP_NO);
				param.put("P_INCREMENT_DATE", new java.sql.Date(data.INCREMENT_DATE.getTime()));
				param.put("P_INCREMENT_TYPE", data.INCREMENT_TYPE);
				param.put("P_ACTUAL_INCR_ON", data.ACTUAL_INCR_ON);
				param.put("P_ACTUAL_INCR_AMT", data.ACTUAL_INCR_AMT);
				param.put("P_ACTUAL_INCR_PER", data.ACTUAL_INCR_PER);
				param.put("P_MAX_AMT", data.MAX_AMT);
				param.put("P_MIN_AMT", data.MIN_AMT);
				param.put("G_COMPANY_NO", auth.getCompanyNo());
				param.put("G_USER_NO", auth.getUserNo());

				try {
					param = spRepo.callProcedure("PG_HR1305_INCREMENT_MASS_CALC", param);

					if (param.get("P_OUT_CODE") != null && param.get("P_OUT_CODE").toString().equals("001")) {
						data = setOutputForHrIncrement(data, param);
					}

				} catch (UncategorizedSQLException e) {
					SQLException sqlEx = (SQLException) e.getCause();
					String errorMessage = extractUserMessage(sqlEx.getMessage());
					System.err.println("Database error caught: " + errorMessage);
				} catch (Exception e) {
					System.err.println("Database error caught: " + e.getMessage());
				}
			}

			returnList.add(data);
		}

		return AppResponse.build(HttpStatus.OK).body(returnList);
	}

	public Map<String, Object> getMsg(HrIncrement data) {
		Map<String, Object> result = new HashMap<>();

		if (data.INCREMENT_DATE == null) {
			result.put("Msg", "INCREMENT_DATE null found of " + data.EMP_NAME_ID);
		} else if (data.INCREMENT_TYPE == null) {
			result.put("Msg", "INCREMENT_TYPE null found of " + data.EMP_NAME_ID);
		} else if (data.ACTUAL_INCR_ON == null) {
			result.put("Msg", "ACTUAL_INCR_ON null found of " + data.EMP_NAME_ID);
		} else if (data.OLD_BASIC == null) {
			result.put("Msg", "OLD_BASIC null found of " + data.EMP_NAME_ID);
		} else if (data.OLD_GROSS == null) {
			result.put("Msg", "OLD_GROSS null found of " + data.EMP_NAME_ID);
		} else if (data.NEW_BASIC == null) {
			result.put("Msg", "NEW_BASIC null found of " + data.EMP_NAME_ID);
		} else if (data.NEW_GROSS == null) {
			result.put("Msg", "NEW_GROSS null found of " + data.EMP_NAME_ID);
		}

		return result;
	}

	public HrIncrement setOutputForHrIncrement(HrIncrement entity, Map<String, Object> result) {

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
			entity.ACTUAL_INCR_AMT = Double.parseDouble(aiAmt);
		}
		if (result.get("P_OUT_ACTUAL_INCR_PER") != null) {
			String aiPer = result.get("P_OUT_ACTUAL_INCR_PER").toString();
			entity.ACTUAL_INCR_PER = Double.parseDouble(aiPer);
		}

		return entity;
	}

	@Override
	public AppResponse incrementMassValCheck(List<Map<String, Object>> dataList) {
		if (dataList == null || dataList.isEmpty()) {
			return AppResponse.build(HttpStatus.BAD_REQUEST).body("Data list is empty or null");
		}

		List<Map<String, Object>> returnList = new ArrayList<>();

		for (Map<String, Object> data : dataList) {
			if (data.get("EMP_NO") != null && data.get("MASS_INCR_DATE") != null
					&& data.get("MASS_INCR_TYPE") != null) {
				Map<String, Object> param = new HashMap<>();

				param.put("P_EMP_NO", data.get("EMP_NO"));
				param.put("P_MASS_INCR_DATE", data.get("MASS_INCR_DATE"));
				param.put("P_MASS_INCR_TYPE", data.get("MASS_INCR_TYPE"));
				param.put("G_COMPANY_NO", auth.getCompanyNo());
				param.put("G_USER_NO", auth.getUserNo());

				try {
					int result = spRepo.callFunctionNumber("FG_HR1305_INCREMENT_MASS_VAL_CHK", param).intValue();
					data.put("result", result);
				} catch (UncategorizedSQLException e) {
					SQLException sqlEx = (SQLException) e.getCause();
					String errorMessage = extractUserMessage(sqlEx.getMessage());
					System.err.println("Database error caught: " + errorMessage);
				} catch (Exception e) {
					System.err.println("Database error caught: " + e.getMessage());
				}
			}

			returnList.add(data);
		}

		return AppResponse.build(HttpStatus.OK).body(returnList);
	}

}
