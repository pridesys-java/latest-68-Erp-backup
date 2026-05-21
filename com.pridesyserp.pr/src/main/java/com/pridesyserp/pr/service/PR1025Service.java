package com.pridesyserp.pr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.pr.jpa.entity.PrProcess;
import com.pridesyserp.pr.jpa.entity.PrWiseMachine;
import com.pridesyserp.pr.jpa.repo.PrProcessRepo;
import com.pridesyserp.pr.jpa.repo.PrWiseMachineRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PR1025Service {
	private final PrProcessRepo prProcessRepo;
	private final PrWiseMachineRepo prWiseMachineRepo;
	private final ModelService modelService;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> prProcess(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, PrProcess.class);
		ObjectMapper objectMapper = new ObjectMapper();
		PrProcess master = objectMapper.convertValue(masterData, PrProcess.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(prProcessRepo, master);

			request.put(commonService.getPkName(PrProcess.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrProcess.class, masterData);
		}

		if (request.get("PR_WISE_MACHINE") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(prWiseMachineRepo, master,
					(List<Map<String, Object>>) request.get("PR_WISE_MACHINE"), PrWiseMachine.class);

			request.put("PR_WISE_MACHINE", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			prProcessRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
