package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

import com.pridesyserp.gr.jpa.entity.GrMachine;
import com.pridesyserp.gr.jpa.entity.GrOperation;
import com.pridesyserp.gr.jpa.repo.GrMachineRepo;
import com.pridesyserp.gr.jpa.repo.GrOperationRepo;

import lombok.RequiredArgsConstructor;
//#IMPORT_SECTION#

@Service
@RequiredArgsConstructor
public class GR1503Service {
	private final ModelService modelService;
	private final GrOperationRepo masterRepo;
	private final KeyDao keyDao;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> grOperation(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrOperation.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrOperation master = objectMapper.convertValue(masterData, GrOperation.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			String id = keyDao.getNewId("GR_OPERATION", "OPERATION_ID", null, null, null, null);
			master.OPERATION_ID = id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrOperation.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("OPERATION_ID", master.OPERATION_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrOperation.class, masterData);
		} else if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
