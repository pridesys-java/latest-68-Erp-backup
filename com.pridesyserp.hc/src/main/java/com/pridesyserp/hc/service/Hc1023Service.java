package com.pridesyserp.hc.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.HcBuyercontry;
import com.pridesyserp.hc.jpa.entity.HcBuyerdept;
import com.pridesyserp.hc.jpa.entity.HcBuyerseason;
import com.pridesyserp.hc.jpa.entity.HcBuyerstyle;
import com.pridesyserp.hc.jpa.entity.SlCustomer;
import com.pridesyserp.hc.jpa.repo.HcBuyercontryRepo;
import com.pridesyserp.hc.jpa.repo.HcBuyerdeptRepo;
import com.pridesyserp.hc.jpa.repo.HcBuyerseasonRepo;
import com.pridesyserp.hc.jpa.repo.HcBuyerstyleRepo;

import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1023Service {

	private final ModelService modelService;
	private final HcBuyerdeptRepo deptRepo;
	private final HcBuyerseasonRepo seasonRepo;
	private final CommonService commonService;
	private final HcBuyerstyleRepo buyerstyleRepo;
	private final HcBuyercontryRepo buyercontryRepo;

	@Transactional
	public Map<String, Object> saveHcCustomer(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlCustomer.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SlCustomer master = objectMapper.convertValue(masterData, SlCustomer.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlCustomer.class, masterData);
		}
		if (request.get("HC_BUYERDEPT") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(deptRepo,
					(List<Map<String, Object>>) request.get("HC_BUYERDEPT"), HcBuyerdept.class);

			request.put("HC_BUYERDEPT", srlDtlList);
		}
		if (request.get("HC_BUYERSEASON") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(seasonRepo,
					(List<Map<String, Object>>) request.get("HC_BUYERSEASON"), HcBuyerseason.class);

			request.put("HC_BUYERSEASON", srlDtlList);
		}
		if (request.get("HC_BUYERSTYLE") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(buyerstyleRepo,
					(List<Map<String, Object>>) request.get("HC_BUYERSTYLE"), HcBuyerstyle.class);

			request.put("HC_BUYERSTYLE", srlDtlList);
		}
		if (request.get("HC_BUYERCOUNTRY") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(buyercontryRepo,
					(List<Map<String, Object>>) request.get("HC_BUYERCOUNTRY"), HcBuyercontry.class);

			request.put("HC_BUYERCOUNTRY", srlDtlList);
		}

		return request;

	}

}
