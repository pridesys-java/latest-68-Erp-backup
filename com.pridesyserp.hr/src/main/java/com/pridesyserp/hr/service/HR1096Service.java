package com.pridesyserp.hr.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrSaLookupdtl;
import com.pridesyserp.hr.jpa.entity.HrTrItemAllocation;
import com.pridesyserp.hr.jpa.entity.HrTrItemTrack;
import com.pridesyserp.hr.jpa.repo.HrSaLookupdtlRepo;

@Service
public class HR1096Service {

	@Autowired
	HrSaLookupdtlRepo lookupdtlRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	private CommonService commonService;

	@Transactional
	public List<Map<String, Object>> saveTranportStoppage(List<Map<String, Object>> requestList) {

		for (Map<String, Object> request : requestList) {

			Map<String, Object> masterData = modelService.filterByEntity(request, HrSaLookupdtl.class);
			ObjectMapper objectMapper = new ObjectMapper();
			HrSaLookupdtl dtl = objectMapper.convertValue(masterData, HrSaLookupdtl.class);

			if (dtl.LOOKUP_NO == null) {
				continue;
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.LOOKUPDTL_NO = lookupdtlRepo.getLookupDtlNoByLookupNo(dtl.LOOKUP_NO);
				if (dtl.LOOKUPDTL_NO == null) {
					dtl.LOOKUPDTL_NO = 60000L;
				}
				dtl = modelService.save(lookupdtlRepo, dtl);

				request.put(commonService.getPkName(HrSaLookupdtl.class), dtl.pickNo());
				request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), HrSaLookupdtl.class, masterData);
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				lookupdtlRepo.delete(dtl);
			}
		}

		return requestList;
	}

}
