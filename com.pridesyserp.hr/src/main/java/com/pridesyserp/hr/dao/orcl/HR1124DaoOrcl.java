/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1124Dao;
import com.pridesyserp.hr.dto.HR1124Dto;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.entity.HrEmppayroll;
import com.pridesyserp.hr.jpa.entity.HrEmppayrolldtl;
import com.pridesyserp.hr.jpa.entity.HrManualEmppayroll;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
import com.pridesyserp.hr.jpa.repo.HrEmppayrollRepo;
import com.pridesyserp.hr.jpa.repo.HrEmppayrolldtlRepo;
import com.pridesyserp.hr.jpa.repo.HrManualEmppayrollRepo;
import lombok.RequiredArgsConstructor;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class HR1124DaoOrcl implements HR1124Dao {
	private final SpRepo spRepo;
	private final AuthService auth;
	private final HrEmpRepo hrEmpRepo;
	private final HrEmppayrollRepo hrEmppayrollRepo;
	private final HrManualEmppayrollRepo manualEmppayrollRepo;
	private final HrEmppayrolldtlRepo emppayrolldtlRepo;

	@Override
	public Map applyJobTitlePayroll() {
		Map response = new HashMap<>();
		List<HR1124Dto> successList = new ArrayList<>();
		List<HR1124Dto> failList = new ArrayList<>();
		Map resultSet = new HashMap<>();
		List<HrManualEmppayroll> listData = manualEmppayrollRepo.findPayrollWhenEmpPayrollNONull();

		for (HrManualEmppayroll data : listData) {
			List<HrEmppayroll> payrollList = new ArrayList<>();
			Map<String, Object> payScaleMap = new HashMap<>();
			Map<String, Object> vpdMap = new HashMap<>();
			HR1124Dto dto = new HR1124Dto();

			vpdMap.put("p_company_no", data.COMPANY_NO);
			spRepo.callProcedure("k_vpd_context", "p_set_context", vpdMap);

			HrEmp empFromDb = hrEmpRepo.getEmpByEmpNo(data.EMP_NO);

			if (empFromDb != null) {

				if (empFromDb.EMP_NO != null && empFromDb.JOBTITLE_NO != null && empFromDb.JOBTITLE_DATE != null) {
					payrollList = hrEmppayrollRepo.findPayrollByJobtitleNoJobtitleDateEmpNo(empFromDb.JOBTITLE_NO,
							empFromDb.JOBTITLE_DATE, empFromDb.EMP_NO);
				}

				if (payrollList.isEmpty() && empFromDb.SCALE_NO != null && empFromDb.STEP_NO != null) {
					payScaleMap = hrEmppayrollRepo.findPayScaleByScaleNoAndStepNo(empFromDb.SCALE_NO,
							empFromDb.STEP_NO);
				}

				if (payScaleMap.get("STEP_BASIC") != null
						&& Double.parseDouble(payScaleMap.get("STEP_BASIC").toString()) > 0) {
					if (payScaleMap.get("STEP_NO") != null) {
						Map<String, Object> params = new HashMap<>();
						params.put("P_EMP_NO", empFromDb.EMP_NO);
						params.put("P_JOBTITLE_NO", empFromDb.JOBTITLE_NO);
						params.put("P_JOBTITLE_DATE", empFromDb.JOBTITLE_DATE != null ? empFromDb.JOBTITLE_DATE
								: new java.sql.Date(System.currentTimeMillis()));
						params.put("P_SS_CREATOR", auth.getUserNo());
						params.put("P_SS_CREATED_ON", new java.sql.Date(System.currentTimeMillis()));
						params.put("P_BU_NO", empFromDb.BU_NO);
						params.put("P_SCALE_NO", empFromDb.SCALE_NO);
						params.put("P_STEP_NO", empFromDb.STEP_NO);
						params.put("P_TRANSFER_NO", null);
						params.put("P_INCREMENT_NO", null);
						params.put("P_BASIC_AMT", null);
						params.put("P_GROSS", null);

						try {
							resultSet = new HashMap<>();
							resultSet = spRepo.callProcedure("K_HR_PAYROLL", "P_APPLY_JOBTITLE_PAYROLL_STEP_FOR_JAVA",
									params);
						} catch (UncategorizedSQLException e) {
							SQLException sqlEx = (SQLException) e.getCause();
							String errorMessage = extractUserMessage(sqlEx.getMessage());
							dto = new HR1124Dto();
							dto.MESSAGE = errorMessage;
							dto.EMP_NO = empFromDb.EMP_NO;
							dto.EMP_ID = empFromDb.EMP_ID;
							dto.EMP_NAME_ID = empFromDb.EMP_NAME_ID;
							failList.add(dto);
						} catch (Exception e) {
							SQLException sqlEx = (SQLException) e.getCause();
							String errorMessage = extractUserMessage(sqlEx.getMessage());
							dto = new HR1124Dto();
							dto.MESSAGE = errorMessage;
							dto.EMP_NO = empFromDb.EMP_NO;
							dto.EMP_ID = empFromDb.EMP_ID;
							dto.EMP_NAME_ID = empFromDb.EMP_NAME_ID;
							failList.add(dto);
						}

					} else {
						dto = new HR1124Dto();
						dto.EMP_NO = empFromDb.EMP_NO;
						dto.EMP_ID = empFromDb.EMP_ID;
						dto.EMP_NAME_ID = empFromDb.EMP_NAME_ID;
						dto.MESSAGE = "Employee payscale step not defined.";
						failList.add(dto);
					}

				} else {
					Map<String, Object> params = new HashMap<>();
					params.put("P_EMP_NO", empFromDb.EMP_NO);
					params.put("P_JOBTITLE_NO", empFromDb.JOBTITLE_NO);
					params.put("P_JOBTITLE_DATE", empFromDb.JOBTITLE_DATE != null ? empFromDb.JOBTITLE_DATE
							: new java.sql.Date(System.currentTimeMillis()));
					params.put("P_SS_CREATOR", auth.getUserNo());
					params.put("P_SS_CREATED_ON", new java.sql.Date(System.currentTimeMillis()));
					params.put("P_SCALE_NO", empFromDb.SCALE_NO);
					params.put("P_STEP_NO", empFromDb.STEP_NO);
					params.put("P_BU_NO", null);
					params.put("P_TRANSFER_NO", null);
					params.put("p_emp_payroll_no", null);

					try {
						resultSet = new HashMap<>();
						resultSet = spRepo.callProcedure("K_HR_PAYROLL", "P_APPLY_JOBTITLE_PAYROLL_FOR_JAVA", params);
						System.out.println(resultSet);
					} catch (UncategorizedSQLException e) {
						SQLException sqlEx = (SQLException) e.getCause();
						String errorMessage = extractUserMessage(sqlEx.getMessage());
						dto = new HR1124Dto();
						dto.MESSAGE = errorMessage;
						dto.EMP_NO = empFromDb.EMP_NO;
						dto.EMP_ID = empFromDb.EMP_ID;
						dto.EMP_NAME_ID = empFromDb.EMP_NAME_ID;
						failList.add(dto);
					} catch (Exception e) {
						SQLException sqlEx = (SQLException) e.getCause();
						String errorMessage = extractUserMessage(sqlEx.getMessage());
						dto = new HR1124Dto();
						dto.MESSAGE = errorMessage;
						dto.EMP_NO = empFromDb.EMP_NO;
						dto.EMP_ID = empFromDb.EMP_ID;
						dto.EMP_NAME_ID = empFromDb.EMP_NAME_ID;
						failList.add(dto);
					}
				}
			}

			if (resultSet != null && resultSet.get("P_EMP_PAYROLL_NO") != null) {
				Long payrollNo = Long.parseLong(resultSet.get("P_EMP_PAYROLL_NO").toString());
				manualEmppayrollRepo.updateManualPayroll(empFromDb.EMP_NO, payrollNo);
				dto = prepareManualEmppayrollDto(empFromDb, payrollNo, dto);
				successList.add(dto);
			}

		}

		response.put("Fail Data", failList);
		response.put("Success Data", successList);

		return response;
	}

	public HR1124Dto prepareManualEmppayrollDto(HrEmp empData, Long payrollNo, HR1124Dto dtoData) {

		Map vData = manualEmppayrollRepo.getDataFromHrEmpViewByEmpNo(empData.EMP_NO);

		dtoData.EMP_NAME_ID = vData.get("EMP_NAME_ID") == null ? null : vData.get("EMP_NAME_ID").toString();
		dtoData.JOBTITLE = vData.get("JOBTITLE") == null ? null : vData.get("JOBTITLE").toString();
		dtoData.GRADE_STEP = vData.get("GRADE_STEP") == null ? null : vData.get("GRADE_STEP").toString();
		dtoData.ACTIVE_STAT = vData.get("ACTIVE_STAT") == null ? null
				: Long.parseLong(vData.get("ACTIVE_STAT").toString());

		dtoData.DTL_LIST = getEmpPayrollDtlList(payrollNo);

		dtoData.EMPPAYROLL_NO = payrollNo;
		dtoData.MESSAGE = "Employee payroll creation Successful.";

		return dtoData;
	}

	public List<HrEmppayrolldtl> getEmpPayrollDtlList(Long payrollNo) {
		List<Object[]> resultList = manualEmppayrollRepo.getEmpPayrollDtlDataByNo(payrollNo);
		List<HrEmppayrolldtl> payrollDtlList = new ArrayList<>();

		for (Object[] row : resultList) {
			HrEmppayrolldtl payrollDtl = new HrEmppayrolldtl();

			payrollDtl.ELEMENT_NAME = row[0] != null ? (String) row[0] : null;
			payrollDtl.EMPPAYROLLDTL_NO = row[1] != null ? ((Number) row[1]).longValue() : null;
			payrollDtl.EMPPAYROLL_NO = row[2] != null ? ((Number) row[2]).longValue() : null;
			payrollDtl.ELEMENT_NO = row[3] != null ? ((Number) row[3]).longValue() : null;
			payrollDtl.AMT = row[4] != null ? ((Number) row[4]).doubleValue() : null;
			payrollDtl.PER = row[5] != null ? ((Number) row[5]).doubleValue() : null;
			payrollDtl.PERON = row[6] != null ? (String) row[6] : null;
			payrollDtl.PROVISION_MONTH = row[7] != null ? ((Number) row[7]).doubleValue() : null;
			payrollDtl.ACTIVE = row[8] != null ? ((Number) row[8]).longValue() : null;
			payrollDtl.MAX_AMT = row[9] != null ? ((Number) row[9]).doubleValue() : null;
			payrollDtl.CASH_AMT = row[10] != null ? ((Number) row[10]).doubleValue() : null;
			payrollDtl.CHEQUE_AMT = row[11] != null ? ((Number) row[11]).doubleValue() : null;
			payrollDtl.CASH_RATIO = row[12] != null ? ((Number) row[12]).longValue() : null;
			payrollDtl.CHEQUE_RATIO = row[13] != null ? ((Number) row[13]).longValue() : null;
			payrollDtl.IS_GROSS = row[14] != null ? ((Number) row[14]).longValue() : null;
			payrollDtl.JTPAYROLL_NO = row[15] != null ? ((Number) row[15]).longValue() : null;
			payrollDtl.EFFECTIVE_DATE = row[16] != null ? (Date) row[16] : null;
			payrollDtl.COMPANY_NO = row[17] != null ? ((Number) row[17]).longValue() : null;
			payrollDtl.FLAG_FOR_AREAR = row[18] != null ? ((Number) row[18]).longValue() : null;
			payrollDtl.PERCENT = row[19] != null ? ((Number) row[19]).doubleValue() : null;
			payrollDtl.MIN_AMT = row[20] != null ? ((Number) row[20]).longValue() : null;
			payrollDtl.END_DATE = row[21] != null ? (Date) row[21] : null;

			payrollDtlList.add(payrollDtl);
		}
		return payrollDtlList;
	}

	private String extractUserMessage(String fullMessage) {
		if (fullMessage.contains("ORA-20900")) {
			int startIndex = fullMessage.indexOf("ORA-20900:");
			int endIndex = fullMessage.indexOf("\n", startIndex);
			if (startIndex != -1 && endIndex != -1) {
				return fullMessage.substring(startIndex + "ORA-20900:".length(), endIndex).trim();
			}
		}
		return "An error occurred while processing the payroll data.";
	}

}