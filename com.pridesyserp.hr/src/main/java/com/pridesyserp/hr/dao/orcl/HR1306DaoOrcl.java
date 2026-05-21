/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.hr.dao.HR1306Dao;
import com.pridesyserp.hr.jpa.entity.HrTransferReq;

import lombok.RequiredArgsConstructor;

import java.sql.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class HR1306DaoOrcl implements HR1306Dao {

	@Autowired
	SpRepo spRepo;

	public String getTransferReqId(HrTransferReq master) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_SUBMENU_ID", "HR_1306");
		param.put("P_TAB_NAME", "HR_TRANSFER_REQ");
		param.put("P_COL_NAME", "TRANSFER_REQ_ID");
		param.put("P_PK_NO", master.pickNo());
		param.put("P_PREFIX_CHAR", null);
		param.put("P_SYSDATE", null);
		param.put("P_KEY_VAL", null);

		String id = spRepo.callFunctionString("F_COM_PKID", param);
		return id;
	}

	@Override
	public Long getOldBasic(Long empNo, Date transferDate) {
		Map<String, Object> param = new HashMap<>();
		param.put("p_emp_no", empNo);
		param.put("p_date", transferDate);
		param.put("p_emppayroll_no", null);

		Number oldBasic = spRepo.callFunctionNumber("K_HR_PAYROLL", "F_EMP_BASIC", param);
		if (oldBasic != null) {
			return oldBasic.longValue();
		}

		return 0L;
	}

	@Override
	public Long getOldGross(Long empNo, Date transferDate) {
		Map<String, Object> param = new HashMap<>();
		param.put("p_emp_no", empNo);
		param.put("p_date", transferDate);
		param.put("p_emppayroll_no", null);
		param.put("p_old_gross", null);

		Number oldGross = spRepo.callFunctionNumber("K_HR_PAYROLL", "F_EMP_GROSS", param);
		if (oldGross != null) {
			return oldGross.longValue();
		}
		
		return 0L;
	}

}
