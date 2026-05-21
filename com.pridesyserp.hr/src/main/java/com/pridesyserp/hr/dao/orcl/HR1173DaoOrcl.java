/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1173Dao;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class HR1173DaoOrcl implements HR1173Dao {

	@Autowired
	SpRepo spRepo;

	@Override
	public Map<String, Object> saveHrEmpPayrollSetup(List<Map<String, Object>> dataList) {

		Map result = new HashMap<>();

		for (Map<String, Object> data : dataList) {
			Map<String, Object> param = new HashMap<>();

			param.put("P_SCALE_NO", data.get("SCALE_NO"));
			param.put("P_STEP_NO", data.get("STEP_NO"));
			param.put("P_CHK_COPY", data.get("CHK_COPY"));
			param.put("P_OVERWRITE", data.get("OVERWRITE"));
			param.put("P_EMP_NO", data.get("EMP_NO"));
			param.put("P_JOBTITLE_NO", data.get("JOBTITLE_NO"));
			param.put("P_JOBTITLE_DATE", data.get("JOBTITLE_DATE"));
			param.put("P_BU_NO", data.get("BU_NO"));
			param.put("P_EFFECTIVE_DATE", data.get("EFFECTIVE_DATE"));
			param.put("P_EMP_NAME_ID", data.get("EMP_NAME_ID"));

			result = spRepo.callProcedure(null, "PS_HR1173_PAYROLL_SETUP", param);
		}

		return result;

	}

	@Override
	public Map savePayrollDtlUpdIns(List<Map<String, Object>> dataList) {

		Map result = new HashMap<>();

		for (Map<String, Object> data : dataList) {
			Map<String, Object> param = new HashMap<>();

			param.put("P_EMPPAYROLL_INI_NO", data.get("EMPPAYROLL_INI_NO"));
			param.put("P_ELEMENT_NO", data.get("ELEMENT_NO"));
			param.put("P_AMT", data.get("AMT"));
			param.put("P_PER", data.get("PER"));
			param.put("P_PERON", data.get("PERON"));
			param.put("P_PROVISION_MONTH", data.get("PROVISION_MONTH"));
			param.put("P_ACTIVE", data.get("ACTIVE"));
			param.put("P_MAX_AMT", data.get("MAX_AMT"));

			result = spRepo.callProcedure(null, "PS_HR1173_PAYROLLDTL_UPD_INS", param);
		}

		return result;

	}

}
