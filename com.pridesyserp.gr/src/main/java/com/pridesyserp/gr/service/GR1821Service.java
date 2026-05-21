package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.SlSalescontract;
import com.pridesyserp.gr.jpa.entity.SlSalescontractdtl;
import com.pridesyserp.gr.jpa.repo.GrSlSalescontractRepo;
import com.pridesyserp.gr.jpa.repo.GrSlSalescontractdtlRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1821Service {

	private final ModelService modelService;
	private final GrSlSalescontractRepo masterRepo;
	private final GrSlSalescontractdtlRepo dtlRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlSalescontract.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SlSalescontract master = objectMapper.convertValue(masterData, SlSalescontract.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlSalescontract.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlSalescontract.class, masterData);
		}

		if (request.get("SL_SALESCONTRACTDTL") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("SL_SALESCONTRACTDTL"), SlSalescontractdtl.class);

			request.put("SL_SALESCONTRACTDTL", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}
}
