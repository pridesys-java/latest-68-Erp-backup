/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1011Dao;
import com.pridesyserp.sl.dao.SL1012Dao;
import com.pridesyserp.sl.jpa.entity.SlPi;

import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
@RequiredArgsConstructor
public class SL1012DaoOrcl implements SL1012Dao {

	private final SpRepo spRepo;
	private final AuthService auth;

	@Override
	public Map attachableproformainvoice(List<Map<String, Object>> dataList) {
		Map response = new HashMap<>();

		for (Map<String, Object> data : dataList) {

			Map<String, Object> param = new HashMap();
			param.put("P_PI_NO", data.get("PI_NO"));
			param.put("P_CONTRACT_NO", data.get("CONTRACT_NO"));
			param.put("P_INTERNAL_SALES_FLAG", data.get("INTERNAL_SALES_FLAG"));
			param.put("P_MAX_VALUE", data.get("MAX_VALUE"));
			param.put("P_COST_NO", data.get("COST_NO"));
			param.put("P_REF_CUSTOMER_NAME", data.get("REF_CUSTOMER_NAME"));
			param.put("P_TOTAL_VALUE", data.get("TOTAL_VALUE"));

			param.put("G_COMPANY_NO", auth.getCompanyNo());
			param.put("G_USER_NO", auth.getUserNo());
			try {
				response = new HashMap<>();
				response = spRepo.callProcedure(null, "PS_SL1012_PROFORMA_ATTACH", param);

				if (!response.get("P_OUT_CODE").equals("001")) {
					break;
				}

			} catch (Exception e) {
				response.put("P_OUT_CODE", "000");
				response.put("P_OUT_MSG", e.getMessage());
				break;
			}

		}

		return response;
	}

}