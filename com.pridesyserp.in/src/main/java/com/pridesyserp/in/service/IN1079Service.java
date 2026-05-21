package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InSuppoffer;
import com.pridesyserp.in.jpa.entity.InSuppofferAm;
import com.pridesyserp.in.jpa.entity.InSuppofferdtlAm;
import com.pridesyserp.in.jpa.repo.InSuppofferAmRepo;
import com.pridesyserp.in.jpa.repo.InSuppofferdtlAmRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 16 September 2025
 */

@Service
@RequiredArgsConstructor
public class IN1079Service {

	private final ModelService modelService;
	private final InSuppofferAmRepo masterRepo;
	private final InSuppofferdtlAmRepo dtlRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveInSuppofferAm(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InSuppofferAm.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InSuppoffer master = objectMapper.convertValue(masterData, InSuppoffer.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InSuppoffer.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InSuppoffer.class, masterData);
		}

		if (request.get("IN_SUPPOFFERDTL_AM") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("IN_SUPPOFFERDTL_AM"), InSuppofferdtlAm.class);

			request.put("IN_SUPPOFFERDTL_AM", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;
	}

}
