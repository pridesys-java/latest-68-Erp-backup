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
import com.pridesyserp.hr.jpa.entity.HrTrItemAllocation;
import com.pridesyserp.hr.jpa.entity.HrTrItemTrack;
import com.pridesyserp.hr.jpa.repo.TrItemAllocationRepo;
import com.pridesyserp.hr.jpa.repo.TrItemTrackRepo;

@Service
public class HR1327Service {

	@Autowired
	ModelService modelService;

	@Autowired
	TrItemTrackRepo masterRepo;

	@Autowired
	TrItemAllocationRepo dtlRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveItemTrack(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HrTrItemTrack.class);
		if (request.get("TR_ITEM_ALLOCATION") != null) {
			masterData.put("TR_ITEM_ALLOCATION",
					modelService.getDtlList(request, "TR_ITEM_ALLOCATION", HrTrItemAllocation.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		HrTrItemTrack master = objectMapper.convertValue(masterData, HrTrItemTrack.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HrTrItemTrack.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrTrItemTrack.class, masterData);
		}

		if (master.TR_ITEM_ALLOCATION != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("TR_ITEM_ALLOCATION"), HrTrItemAllocation.class);

			request.put("TR_ITEM_ALLOCATION", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}
		return request;
	}

}
