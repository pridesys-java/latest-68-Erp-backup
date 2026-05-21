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
import com.pridesyserp.pr.jpa.entity.PrFgformuladtl;
import com.pridesyserp.pr.jpa.entity.PrInItemcost;
import com.pridesyserp.pr.jpa.entity.PrMachine;
import com.pridesyserp.pr.jpa.entity.PrMachinefg;
import com.pridesyserp.pr.jpa.repo.PrFgformuladtlRepo;
import com.pridesyserp.pr.jpa.repo.PrInItemcostRepo;
import com.pridesyserp.pr.jpa.repo.PrMachineRepo;
import com.pridesyserp.pr.jpa.repo.PrMachinefgRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PR1011Service {

	private final ModelService modelService;
	private final PrMachineRepo masterRepo;
	private final PrMachinefgRepo dtlRepo;
	private final PrFgformuladtlRepo fgformuladtlRepo;
	private final PrInItemcostRepo itemcostRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveMachineSetup(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, PrMachine.class);
		ObjectMapper objectMapper = new ObjectMapper();
		PrMachine master = objectMapper.convertValue(masterData, PrMachine.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(PrMachine.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrMachine.class, masterData);
		}

		if (request.get("PR_MACHINEFG") != null) {
			List<Map<String, Object>> dtlList = saveDtls(master,
					(List<Map<String, Object>>) request.get("PR_MACHINEFG"), PrMachinefg.class);

			request.put("PR_MACHINEFG", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(PrMachine master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			PrMachinefg dtlTrn = objectMapper.convertValue(dtlData, PrMachinefg.class);

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
				dtlTrn.MACHINE_NO = master.MACHINE_NO;
				dtlTrn = modelService.save(dtlRepo, dtlTrn);

				data.put(commonService.getPkName(entityClass), dtlTrn.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("MACHINE_NO", dtlTrn.MACHINE_NO);
				data.put("message", dtlTrn.MACHINEFG_NO + " inserted successfully!");
			} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);

				data.put("message", dtlTrn.MACHINEFG_NO + " updated successfully!");
			}

			if (data.get("PR_FGFORMULADTL") != null) {
				List<Map<String, Object>> locDtlList = modelService.saveDtl(fgformuladtlRepo, dtlTrn,
						(List<Map<String, Object>>) data.get("PR_FGFORMULADTL"), PrFgformuladtl.class);

				data.put("PR_FGFORMULADTL", locDtlList);
			}

			if (data.get("IN_ITEMCOST") != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(itemcostRepo, dtlTrn,
						(List<Map<String, Object>>) data.get("IN_ITEMCOST"), PrInItemcost.class);

				data.put("IN_ITEMCOST", srlDtlList);
			}
			responseList.add(data);

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtlTrn.pickNo());
				data.put("message", dtlTrn.MACHINEFG_NO + " deleted successfully!");
			}
		}

		return responseList;
	}

}
