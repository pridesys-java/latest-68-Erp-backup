package com.pridesyserp.pr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.pridesyserp.pr.jpa.entity.PrDesign;
import com.pridesyserp.pr.jpa.entity.PrDesignfg;
import com.pridesyserp.pr.jpa.entity.PrDesignraw;
import com.pridesyserp.pr.jpa.entity.PrFgformuladtl;
import com.pridesyserp.pr.jpa.entity.PrInItemcost;
import com.pridesyserp.pr.jpa.entity.PrMachine;
import com.pridesyserp.pr.jpa.entity.PrMachinefg;
import com.pridesyserp.pr.jpa.entity.PrOper;
import com.pridesyserp.pr.jpa.entity.PrOperdtl;
import com.pridesyserp.pr.jpa.repo.PrDesignRepo;
import com.pridesyserp.pr.jpa.repo.PrDesignfgRepo;
import com.pridesyserp.pr.jpa.repo.PrDesignrawRepo;
import com.pridesyserp.pr.jpa.repo.PrFgformuladtlRepo;
import com.pridesyserp.pr.jpa.repo.PrInItemcostRepo;
import com.pridesyserp.pr.jpa.repo.PrMachineRepo;
import com.pridesyserp.pr.jpa.repo.PrMachinefgRepo;
import com.pridesyserp.pr.jpa.repo.PrOperRepo;
import com.pridesyserp.pr.jpa.repo.PrOperdtlRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PR1016Service {

	private final ModelService modelService;
	private final PrDesignRepo masterRepo;
	private final PrDesignfgRepo dtlRepo;
	private final PrDesignrawRepo designrawRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> savePrDesign(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, PrDesign.class);
		ObjectMapper objectMapper = new ObjectMapper();
		PrDesign master = objectMapper.convertValue(masterData, PrDesign.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(PrDesign.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrDesign.class, masterData);
		}

		if (request.get("PR_DESIGNFG") != null) {
			List<Map<String, Object>> dtlList = saveDtls(master,
					(List<Map<String, Object>>) request.get("PR_DESIGNFG"), PrDesignfg.class);

			request.put("PR_DESIGNFG", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}
	
	
	
	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(PrDesign master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			PrDesignfg dtl = objectMapper.convertValue(dtlData, PrDesignfg.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.DESIGN_NO = master.DESIGN_NO;
				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("DESIGN_NO", dtl.DESIGN_NO);
				data.put("message", dtl.DESIGNFG_NO + " inserted successfully!");
			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

				data.put("message", dtl.DESIGNFG_NO + " updated successfully!");
			}

			if (data.get("PR_DESIGNRAW") != null) {
				List<Map<String, Object>> locDtlList = modelService.saveDtl(designrawRepo, dtl,
						(List<Map<String, Object>>) data.get("PR_DESIGNRAW"), PrDesignraw.class);

				data.put("PR_DESIGNRAW", locDtlList);
			}

		
			responseList.add(data);

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
				data.put("message", dtl.DESIGNFG_NO + " deleted successfully!");
			}
		}

		return responseList;
	}


}
