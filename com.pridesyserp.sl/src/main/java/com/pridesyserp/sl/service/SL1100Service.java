/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlCustTypePriceDtl;
import com.pridesyserp.sl.jpa.entity.SlCusttype;
import com.pridesyserp.sl.jpa.entity.SlCusttypeprice;
import com.pridesyserp.sl.jpa.repo.SlCustTypePriceDtlRepo;
import com.pridesyserp.sl.jpa.repo.SlCusttypeRepo;
import com.pridesyserp.sl.jpa.repo.SlCusttypepriceRepo;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class SL1100Service {

	private final ModelService modelService;
	private final SlCusttypeRepo masterRepo;
	private final SlCusttypepriceRepo priceRepo;
	private final SlCustTypePriceDtlRepo custTypePriceDtlRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveCustomerTypeWisePolicy(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlCusttype.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SlCusttype master = objectMapper.convertValue(masterData, SlCusttype.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlCusttype.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlCusttype.class, masterData);
		}

		if (request.get("SL_CUSTTYPEPRICE") != null) {

			List<Map<String, Object>> dtlList = saveDtls(master,
					(List<Map<String, Object>>) request.get("SL_CUSTTYPEPRICE"), SlCusttypeprice.class);

			request.put("SL_CUSTTYPEPRICE", dtlList);
		}
		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}
		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(SlCusttype master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			SlCusttypeprice dtl = objectMapper.convertValue(dtlData, SlCusttypeprice.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.CUSTTYPE_NO = master.CUSTTYPE_NO;
				dtl = modelService.save(priceRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("CUSTTYPE_NO", dtl.CUSTTYPE_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			}
			if (data.get("SL_CUSTTYPEPRICEDTL") != null) {
				List<Map<String, Object>> grandDtlList = modelService.saveDtl(custTypePriceDtlRepo, dtl,
						(List<Map<String, Object>>) data.get("SL_CUSTTYPEPRICEDTL"), SlCustTypePriceDtl.class);

				data.put("SL_CUSTTYPEPRICEDTL", grandDtlList);
				responseList.add(data);
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				priceRepo.delete(dtl);
			}
		}

		return responseList;
	}

}
